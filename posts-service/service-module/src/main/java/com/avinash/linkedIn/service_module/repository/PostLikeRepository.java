package com.avinash.linkedIn.service_module.repository;

import com.avinash.linkedIn.service_module.entity.PostLike;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PostLikeRepository extends JpaRepository<PostLike,Long> {


    Optional<PostLike> findByUserIdAndPostId(Long userId, Long postId);
}
