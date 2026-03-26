package com.example.movieticketreservation.repository;

import com.example.movieticketreservation.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {


}
