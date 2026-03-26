package com.example.movieticketreservation.controller;


import com.example.movieticketreservation.entity.User;
import com.example.movieticketreservation.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public User createUser(@RequestParam String name, @RequestParam User.Role role, @RequestParam boolean active){
        return userService.createUser(name, role, active);
    }

    @GetMapping
    public List<User> getAllUsers(){
        return userService.getAllUsers();
    }

    @PutMapping("/{id}/active")
    public User activeUser(@PathVariable Long id){
        return userService.activateUser(id);
    }

    @PutMapping("/{id}/deactivate")
    public User deactivateUser(@PathVariable Long id) {
        return userService.deactivateUser(id);
    }





}
