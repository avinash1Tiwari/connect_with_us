package com.avinash.user_management_service.services;


import com.avinash.user_management_service.dto.PostDto;

import java.util.List;

public interface PostService {

    List<PostDto> getAllPosts();

    PostDto createNewPost(PostDto inputPost);

    PostDto updatePost(PostDto inputPost,Long postId);

    PostDto getPostById(Long postId);
}
