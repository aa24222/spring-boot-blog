package com.sivalabs.blog.service;

import com.sivalabs.blog.model.Post;
import com.sivalabs.blog.repository.PostRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PostService {
    
    private final PostRepository postRepository;

    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    public List<Post> getAllPosts() {
        return postRepository.findAll();
    }

    public Post getPostBySlug(String slug) {

        return postRepository.findBySlug(slug)
        .orElseThrow(() -> new RuntimeException("Post not found: " + slug));
    }
}
