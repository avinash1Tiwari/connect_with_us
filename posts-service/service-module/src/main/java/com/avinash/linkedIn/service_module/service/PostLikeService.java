package com.avinash.linkedIn.service_module.service;

import com.avinash.linkedIn.service_module.enums.ReactionType;

public interface PostLikeService {

   public String doReactOnPost(Long userId, Long postId, ReactionType reactionType);
}
