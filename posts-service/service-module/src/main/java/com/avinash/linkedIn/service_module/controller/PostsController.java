package com.avinash.linkedIn.service_module.controller;


import com.avinash.linkedIn.service_module.dto.PostCreateRequestDto;
import com.avinash.linkedIn.service_module.dto.PostResponse;
import com.avinash.linkedIn.service_module.service.PostsService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/posts")
@RequiredArgsConstructor
public class PostsController {

    private final PostsService postsService;

    @PostMapping("/create")
    public ResponseEntity<?> createPost(@RequestBody PostCreateRequestDto post, HttpServletRequest httpServletRequest)
    {
        PostResponse response = postsService.createPost(post,1L);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }


    @GetMapping("/get/{id}")
    public PostResponse getPost(@PathVariable("id") Long id)
    {
        return postsService.getPostById(id);
    }


    @GetMapping("/check")
    public String checkHealth()
    {
       return "ALL ARE WORKING";
    }
}
