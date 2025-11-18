package com.sivalabs.blog.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sivalabs.blog.model.Comment;
import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByPostId(Long postId);
}