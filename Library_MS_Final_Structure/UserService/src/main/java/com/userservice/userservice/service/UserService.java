
package com.userservice.userservice.service;
import java.util.*; import org.springframework.stereotype.Service;
import com.userservice.userservice.repository.UserRepository;
import com.userservice.userservice.models.User;
@Service
public class UserService {
  private final UserRepository repo; public UserService(UserRepository r){ this.repo=r; }
  public List<User> list(){ return repo.findAll(); }
  public Optional<User> byId(Long id){ return repo.findById(id); }
  public boolean exists(Long id){ return repo.exists(id); }
  public User create(User req){ return repo.insert(req); }
  public Optional<User> update(Long id, User req){ return repo.update(id, req); }
  public boolean delete(Long id){ return repo.delete(id); }
}
