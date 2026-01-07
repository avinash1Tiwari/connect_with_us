package com.avinash.user_management_service.controllers;

import com.avinash.user_management_service.dto.PostDto;
import com.avinash.user_management_service.services.PostService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/posts")
@RequiredArgsConstructor
public class PostControllers {
//just to see works on another system
    private final PostService postService;

    @GetMapping
    public ResponseEntity<List<PostDto>> getAllPosts()
    {
        return ResponseEntity.ok(postService.getAllPosts());
    }

    @GetMapping(path = "/{postId}")
    public ResponseEntity<PostDto> getPostById(@PathVariable Long postId)
    {
        return ResponseEntity.ok(postService.getPostById(postId));
    }

    @PostMapping(path = "/create")
    public ResponseEntity<PostDto> createPost(@RequestHeader(value = "Authorization", required = false) String authHeader, @RequestBody PostDto inputPost)
    {
        System.out.println("Auth Header = " + authHeader);
        return ResponseEntity.ok(postService.createNewPost(inputPost));
    }

    @PutMapping("/update/{postId}")
    public ResponseEntity<PostDto> updatePost(@RequestBody PostDto inputPost,@PathVariable Long postId)
    {
        return ResponseEntity.ok(postService.updatePost(inputPost,postId));
    }

}

