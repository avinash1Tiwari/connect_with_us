package com.avinash.linkedIn.service_module.repository;

import com.avinash.linkedIn.service_module.entity.LinkedInPosts;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<LinkedInPosts,Long> {
}
