package com.example.movieticketreservation.service;


import com.example.movieticketreservation.entity.User;
import com.example.movieticketreservation.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User createUser(String name, User.Role role, boolean active) {
        User user = User.builder()
                .name(name)
                .role(role)
                .active(active)
                .createdAt(LocalDateTime.now())
                .build();
        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User activateUser(Long userId) {
        User user = userRepository.findById(userId).orElseThrow();
        user.setActive(true);
        return userRepository.save(user);
    }

    public User deactivateUser(Long userId) {
        User user = userRepository.findById(userId).orElseThrow();
        user.setActive(false);
        return userRepository.save(user);
    }
}





