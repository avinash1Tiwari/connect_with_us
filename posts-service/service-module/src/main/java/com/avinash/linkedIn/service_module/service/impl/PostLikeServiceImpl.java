package com.avinash.linkedIn.service_module.service.impl;

import com.avinash.linkedIn.common_module.exception.BaseException;
import com.avinash.linkedIn.service_module.entity.LinkedInPosts;
import com.avinash.linkedIn.service_module.entity.PostLike;
import com.avinash.linkedIn.service_module.enums.ReactionType;
import com.avinash.linkedIn.service_module.repository.PostLikeRepository;
import com.avinash.linkedIn.service_module.repository.PostRepository;
import com.avinash.linkedIn.service_module.service.PostLikeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PostLikeServiceImpl implements PostLikeService {

    private final PostLikeRepository postLikeRepository;
    private final PostRepository postRepository;

    @Override
    public String doReactOnPost(Long userId, Long postId, ReactionType reaction) {
        try{
            LinkedInPosts post = postRepository.findById(postId).orElseThrow(() -> new BaseException("R_003"));


            Optional<PostLike> existing =
                    postLikeRepository.findByUserIdAndPostId(userId, postId);

            if (existing.isPresent()) {
                PostLike postLike = existing.get();

                if (postLike.getReaction() == reaction) {
                    // same reaction again → remove (toggle off)
                    postLikeRepository.delete(postLike);
                } else {
                    // switch LIKE <-> DISLIKE
                    postLike.setReaction(reaction);
                    postLikeRepository.save(postLike);
                }
            } else {
                // first time reaction
                postLikeRepository.save(
                        PostLike.builder()
                                .userId(userId)
                                .postId(postId)
                                .reaction(reaction)
                                .build()
                );
            }

            return "reacted on post";
        }
        catch (Exception e)
        {
            if(e instanceof BaseException)
                throw e;
            throw new BaseException("R_000");
        }

    }
}
