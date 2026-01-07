package com.avinash.linkedIn.service_module.controller;


import com.avinash.linkedIn.service_module.enums.ReactionType;
import com.avinash.linkedIn.service_module.service.PostLikeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/likes")
@RequiredArgsConstructor
public class PostLikeController {

    private final PostLikeService postLikeService;

    @PostMapping("/create/{userId}/{postId}")
    public String doReactOnPost(@PathVariable("userId") Long userId, @PathVariable("postId") Long postId,@RequestParam("reaction") ReactionType reaction)
    {
        return postLikeService.doReactOnPost(userId,postId,reaction);
    }

}
