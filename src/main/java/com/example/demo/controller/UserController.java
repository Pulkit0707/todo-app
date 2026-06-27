package com.example.demo.controller;

import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping
    public List<User> findAll(){
        return userService.findAll();
    }

    @GetMapping("/id/{id}")
    public User findById(@PathVariable Integer id){
        return userService.findById(id);
    }

    @PostMapping
    public void save(@RequestBody User user){
        userService.saveUser(user);
    }

    @PutMapping
    public void update(@RequestBody User user){
        userService.updateUser(user);
    }

    @DeleteMapping
    public void delete(@RequestBody User user){
        userService.deleteUser(user.getId());
    }
}
