package com.sivalabs.blog.controller.api;

import com.sivalabs.blog.model.Post;
import com.sivalabs.blog.model.User;
import com.sivalabs.blog.repository.UserRepository;
import com.sivalabs.blog.service.PostService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/posts")
public class PostApiController {
    
    private final PostService postService;
    private final UserRepository userRepository;
    
    public PostApiController(PostService postService, UserRepository userRepository) {
        this.postService = postService;
        this.userRepository = userRepository;
    }
    
    // Public - anyone can read
    @GetMapping
    public List<Post> getAllPosts() {
        return postService.getAllPosts();
    }
    
    // Public - anyone can read
    @GetMapping("/{id}")
    public Post getPost(@PathVariable Long id) {
        return postService.getPostById(id);
    }

    @GetMapping("/me")
    public Map<String, String> getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return Map.of(
            "username", authentication.getName(),
            "authenticated", String.valueOf(authentication.isAuthenticated())
        );
    }
    
    // SECURED - Must be logged in to create
    @PostMapping
    public Post createPost(@RequestBody Post post) {
        // Get the AUTHENTICATED user from Spring Security context
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();  // Email of logged-in user
        
        // Find the actual user
        User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        // Use the real logged-in user
        post.setCreatedBy(user);
        post.setCreatedAt(Instant.now());
        
        return postService.save(post);
    }
    
    // SECURED - Must be logged in AND own the post
    @PutMapping("/{id}")
    public Post updatePost(@PathVariable Long id, @RequestBody Post post) {
        // Get authenticated user
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User currentUser = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        // Get the existing post
        Post existingPost = postService.getPostById(id);
        
        // AUTHORIZATION CHECK: Can only edit your own posts
        if (!existingPost.getCreatedBy().getId().equals(currentUser.getId())) {
            throw new RuntimeException("You can only edit your own posts!");
        }
        
        // Update the post
        existingPost.setTitle(post.getTitle());
        existingPost.setSlug(post.getSlug());
        existingPost.setContent(post.getContent());
        existingPost.setUpdatedAt(Instant.now());
        
        return postService.save(existingPost);
    }
    
    // SECURED - Must be logged in AND own the post
    @DeleteMapping("/{id}")
    public void deletePost(@PathVariable Long id) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User currentUser = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        Post post = postService.getPostById(id);
        
        // AUTHORIZATION CHECK: Can only delete your own posts
        if (!post.getCreatedBy().getId().equals(currentUser.getId())) {
            throw new RuntimeException("You can only delete your own posts!");
        }
        
        postService.deleteById(id);
    }
}