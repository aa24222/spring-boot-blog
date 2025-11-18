package com.sivalabs.blog.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sivalabs.blog.model.Comment;

public interface CommentRepository extends JpaRepository<Comment, Long> {
}