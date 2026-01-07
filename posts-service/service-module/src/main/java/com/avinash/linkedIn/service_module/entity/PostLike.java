package com.avinash.linkedIn.service_module.entity;


import com.avinash.linkedIn.common_module.audit.BaseAuditEntity;
import com.avinash.linkedIn.service_module.enums.ReactionType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "i_connect_posts_like")
public class PostLike extends BaseAuditEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long postId;

    @Column(nullable = false)
    private Long userId;

    @Column(name = "reactionType",nullable = false)
    @Enumerated(EnumType.STRING)
    private ReactionType reaction;

}
