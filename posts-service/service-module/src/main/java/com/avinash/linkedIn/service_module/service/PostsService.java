package com.avinash.linkedIn.service_module.service;

import com.avinash.linkedIn.service_module.dto.PostCreateRequestDto;
import com.avinash.linkedIn.service_module.dto.PostResponse;

public interface PostsService {

    public PostResponse createPost(PostCreateRequestDto post,Long userId);
    public PostResponse getPostById(Long id);
}
