package com.acadence.backend.main.service;
import com.acadence.backend.main.model.User;
import com.acadence.backend.main.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class UserService {
    @Autowired private UserRepository repo;
    public User saveUser(User user) { return repo.save(user); }
    public List<User> getAllUsers() { return repo.findAll(); }
    public User login(String email, String pwd) { return repo.findByEmailAndPassword(email, pwd); }
    public User getUserById(Long id) { return repo.findById(id).orElse(null); }
}