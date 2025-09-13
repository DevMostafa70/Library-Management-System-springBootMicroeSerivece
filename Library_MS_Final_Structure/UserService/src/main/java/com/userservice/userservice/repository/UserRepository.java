
package com.userservice.userservice.repository;
import java.util.*; import org.springframework.stereotype.Repository;
import com.userservice.userservice.models.*;
@Repository
public class UserRepository {
  private final Map<Long,User> data = new HashMap<>(); private long nextId=1;
  public List<User> findAll(){ return new ArrayList<>(data.values()); }
  public Optional<User> findById(Long id){ return Optional.ofNullable(data.get(id)); }
  public boolean exists(Long id){ return data.containsKey(id); }
  public synchronized User insert(User u){ long id=nextId++; User s=new User(id,u.name(),u.email(),u.role(),Status.ACTIVE); data.put(id,s); return s; }
  public synchronized Optional<User> update(Long id, User u){ if(!data.containsKey(id)) return Optional.empty(); User s=new User(id,u.name(),u.email(),u.role(),u.status()); data.put(id,s); return Optional.of(s); }
  public boolean delete(Long id){ return data.remove(id)!=null; }
}
