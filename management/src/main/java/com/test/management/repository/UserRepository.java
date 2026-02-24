package com.test.management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.test.management.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}
