package com.sivalabs.blog.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sivalabs.blog.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
}
