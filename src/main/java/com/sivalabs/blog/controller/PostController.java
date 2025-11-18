package com.sivalabs.blog.controller;

import com.sivalabs.blog.model.Post;
import com.sivalabs.blog.model.Comment;
import com.sivalabs.blog.service.PostService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.List;

@Controller
public class PostController {
    
    private final PostService postService;
    
    public PostController(PostService postService) {
        this.postService = postService;
    }
    
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("posts", postService.getAllPosts());
        return "index";
    }
    
    @GetMapping("/posts/{slug}")
    public String viewPost(@PathVariable String slug, Model model) {
        Post post = postService.getPostBySlug(slug);
        List<Comment> comments = postService.getCommentsByPostId(post.getId());
        
        model.addAttribute("post", post);
        model.addAttribute("comments", comments);
        return "post";
    }
}