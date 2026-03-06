package com.example.demo.services;

import org.springframework.stereotype.Service;
import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import java.util.List;

@Service
public class Userservice {

    private final UserRepository Repo;

    public Userservice(UserRepository Repo) {
        this.Repo = Repo;
    }

    public User createUser(User user) {
        return Repo.save(user);
    }

    public List<User> getAllUsers() {
        return Repo.findAll();
    }

    public User getUser(Long id) {
        return Repo.findById(id).orElse(null);
    }

    public User updateUser(Long id, User update_user) {

        User user1 = Repo.findById(id).orElse(null);

        if (user1 != null) {
            user1.setName(update_user.getName());
            user1.setEmail(update_user.getEmail());
            return Repo.save(user1);
        }

        return null;
    }

    public void deleteUser(Long id){
        Repo.deleteById(id);
    }
}