
package com.bookservice.bookservice.repository;
import java.util.*; import org.springframework.stereotype.Repository; import com.bookservice.bookservice.models.Book;
@Repository
public class BookRepository {
  private final Map<Long, Book> data = new HashMap<>(); private long nextId=1;
  public List<Book> findAll(){ return new ArrayList<>(data.values()); }
  public Optional<Book> findById(Long id){ return Optional.ofNullable(data.get(id)); }
  public Book save(Book b){ Long id=b.id()==null?nextId++:b.id(); Book s=new Book(id,b.title(),b.author(),b.quantity()==null?0:b.quantity()); data.put(id,s); return s; }
  public boolean delete(Long id){ return data.remove(id)!=null; }
  public Optional<Book> reserve(Long id){ Book b=data.get(id); if(b==null||b.quantity()==null||b.quantity()<=0) return Optional.empty(); Book u=new Book(b.id(),b.title(),b.author(),b.quantity()-1); data.put(id,u); return Optional.of(u); }
}
