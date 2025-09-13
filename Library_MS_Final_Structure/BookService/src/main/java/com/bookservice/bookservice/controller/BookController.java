
package com.bookservice.bookservice.controller;
import org.springframework.http.ResponseEntity; import org.springframework.validation.annotation.Validated; import org.springframework.web.bind.annotation.*; import org.springframework.web.reactive.function.client.WebClient; import reactor.core.publisher.Mono;
import java.net.URI; import java.util.*; import com.bookservice.bookservice.models.Book; import com.bookservice.bookservice.service.BookService;
@RestController @RequestMapping("/api/v1/books")
public class BookController {
  private final BookService service; private final WebClient.Builder webClientBuilder;
  public BookController(BookService s, WebClient.Builder w){ this.service=s; this.webClientBuilder=w; }
  @GetMapping public List<Book> all(){ return service.list(); }
  @GetMapping("/{id}") public ResponseEntity<Book> byId(@PathVariable Long id){ return service.byId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }
  @PostMapping public ResponseEntity<Book> create(@Validated @RequestBody Book b){ Book saved=service.create(b); return ResponseEntity.created(URI.create("/api/v1/books/"+saved.id())).body(saved); }
  @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){ return service.delete(id)?ResponseEntity.noContent().build():ResponseEntity.notFound().build(); }
  @PostMapping("/{id}/reserve") public Mono<ResponseEntity<?>> reserve(@PathVariable Long id, @RequestParam Long userId, @RequestParam(defaultValue="http://localhost:8081") String userServiceBase){
    WebClient client=webClientBuilder.baseUrl(userServiceBase).build();
    return client.get().uri("/api/v1/users/{id}/exists", userId).retrieve().bodyToMono(Boolean.class).map(exists->{ 
      if(!exists) return ResponseEntity.badRequest().body(Map.of("error","User not found"));
      return service.reserve(id).<ResponseEntity<?>>map(ResponseEntity::ok).orElse(ResponseEntity.badRequest().body(Map.of("error","Out of stock")));
    });
  }
}
