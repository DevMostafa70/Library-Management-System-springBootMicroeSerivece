
package com.bookservice.bookservice.service;
import java.util.*; import org.springframework.stereotype.Service; import com.bookservice.bookservice.repository.BookRepository; import com.bookservice.bookservice.models.Book;
@Service
public class BookService {
  private final BookRepository repo; public BookService(BookRepository r){ this.repo=r; }
  public List<Book> list(){ return repo.findAll(); }
  public Optional<Book> byId(Long id){ return repo.findById(id); }
  public Book create(Book b){ return repo.save(b); }
  public boolean delete(Long id){ return repo.delete(id); }
  public Optional<Book> reserve(Long id){ return repo.reserve(id); }
}
