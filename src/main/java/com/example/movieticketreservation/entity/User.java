package com.example.movieticketreservation.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Enumerated(EnumType.STRING)
    private Role role; // enum Role

    private Boolean active;

    private LocalDateTime createdAt;

    public boolean isActive() {
        return active;
    }

    public enum Role {
        ADMIN, USER
    }
}