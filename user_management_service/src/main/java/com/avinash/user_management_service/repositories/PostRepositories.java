package com.avinash.user_management_service.repositories;

import com.avinash.user_management_service.entities.PostEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PostRepositories extends JpaRepository<PostEntity,Long> {
}
