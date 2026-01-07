package com.avinash.linkedIn.service_module.service.impl;

import com.avinash.linkedIn.common_module.exception.BaseException;
import com.avinash.linkedIn.service_module.dto.PostCreateRequestDto;
import com.avinash.linkedIn.service_module.dto.PostResponse;
import com.avinash.linkedIn.service_module.entity.LinkedInPosts;
import com.avinash.linkedIn.service_module.repository.PostRepository;
import com.avinash.linkedIn.service_module.service.PostsService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostsService {

    @Autowired
    private ModelMapper modelMapper;

    private final PostRepository postRepository;

    @Override
    public PostResponse createPost(PostCreateRequestDto post,Long userId) {
        try{

            LinkedInPosts linkedInPosts = modelMapper.map(post,LinkedInPosts.class);

            linkedInPosts.setCreatedBy(userId);
            linkedInPosts.setModifiedBy(userId);

            LinkedInPosts savedPost = postRepository.save(linkedInPosts);

            PostResponse savedPostResponse =  modelMapper.map(savedPost,PostResponse.class);
            savedPostResponse.setUserId(savedPost.getCreatedBy());
            return savedPostResponse;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public PostResponse getPostById(Long id)
    {
        try{
            LinkedInPosts post = postRepository.findById(id)
                    .orElseThrow(() -> new BaseException("R_003"));

            return modelMapper.map(post,PostResponse.class);
        }
        catch (Exception e)
        {
            if(e instanceof BaseException)
                throw e;
            throw new BaseException("R_000");
        }

    }
}
