package com.example.demo.controller;

import com.example.demo.entity.User;
import com.example.demo.services.Userservice;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/users")
public class Usercontroller {

    private final Userservice service;

    public Usercontroller(Userservice service){
        this.service = service;
    }

    @PostMapping("/adduser")
    public User createUser(@RequestBody User user){
        return service.createUser(user);
    }

    @GetMapping
    public List<User> getUsers(){
        return service.getAllUsers();
    }

    @GetMapping("/{id}")
    public User userDetail(@PathVariable Long id){
        return service.getUser(id);
    }

    @PutMapping("/update/{id}")
    public User updateUser(@PathVariable Long id , @RequestBody User user){
        return service.updateUser(id, user);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteUser(@PathVariable Long id){
        service.deleteUser(id);
    }
}