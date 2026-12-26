package com.complaint.user.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.complaint.user.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);
}