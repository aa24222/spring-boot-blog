package com.sivalabs.blog.controller;

import com.sivalabs.blog.model.Post;
import com.sivalabs.blog.service.PostService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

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
        model.addAttribute("post", postService.getPostBySlug(slug));
        return "post";  // You'll need to create this template
    }
}