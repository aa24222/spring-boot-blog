package com.sivalabs.blog.service;

import com.sivalabs.blog.model.Post;
import com.sivalabs.blog.model.Comment;
import com.sivalabs.blog.repository.PostRepository;
import com.sivalabs.blog.repository.CommentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PostService {
    
    private final PostRepository postRepository;
    private final CommentRepository commentRepository;
    
    public PostService(PostRepository postRepository, CommentRepository commentRepository) {
        this.postRepository = postRepository;
        this.commentRepository = commentRepository;
    }
    
    public List<Post> getAllPosts() {
        return postRepository.findAll();
    }
    
    public Post getPostBySlug(String slug) {
        return postRepository.findBySlug(slug)
            .orElseThrow(() -> new RuntimeException("Post not found: " + slug));
    }
    
    // New methods
    
    public Post getPostById(Long id) {
        return postRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Post not found with id: " + id));
    }
    
    public Post save(Post post) {
        return postRepository.save(post);
    }
    
    public void deleteById(Long id) {
        postRepository.deleteById(id);
    }
    
    public List<Comment> getCommentsByPostId(Long postId) {
        return commentRepository.findByPostId(postId);
    }
}