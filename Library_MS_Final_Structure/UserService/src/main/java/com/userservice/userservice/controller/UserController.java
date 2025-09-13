
package com.userservice.userservice.controller;
import org.springframework.http.ResponseEntity; import org.springframework.validation.annotation.Validated; import org.springframework.web.bind.annotation.*; import java.net.URI; import java.util.List;
import com.userservice.userservice.service.UserService; import com.userservice.userservice.models.User;
@RestController @RequestMapping("/api/v1/users")
public class UserController {
  private final UserService service; public UserController(UserService s){ this.service=s; }
  @GetMapping public List<User> all(){ return service.list(); }
  @GetMapping("/{id}") public ResponseEntity<User> byId(@PathVariable Long id){ return service.byId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }
  @GetMapping("/{id}/exists") public ResponseEntity<Boolean> exists(@PathVariable Long id){ return ResponseEntity.ok(service.exists(id)); }
  @PostMapping public ResponseEntity<User> create(@Validated @RequestBody User req){ User u=service.create(req); return ResponseEntity.created(URI.create("/api/v1/users/"+u.id())).body(u); }
  @PutMapping("/{id}") public ResponseEntity<User> update(@PathVariable Long id, @Validated @RequestBody User req){ return service.update(id, req).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }
  @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){ return service.delete(id)?ResponseEntity.noContent().build():ResponseEntity.notFound().build(); }
}
