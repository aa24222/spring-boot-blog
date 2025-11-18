package com.sivalabs.blog.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sivalabs.blog.model.Post;

import java.util.Optional;
public interface PostRepository extends JpaRepository<Post, Long> {
    Optional<Post> findBySlug(String slug);
}