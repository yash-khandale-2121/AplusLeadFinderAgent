package com.aplus.leadhunter.domain.entity;

import com.aplus.leadhunter.domain.enums.GroupStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.OffsetDateTime;

@Entity
@Table(name = "facebook_groups")
@Getter @Setter @Builder
@NoArgsConstructor @AllArgsConstructor
public class FacebookGroup {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 255)
    private String name;

    @Column(name = "facebook_group_id", nullable = false, unique = true, length = 100)
    private String facebookGroupId;

    @Column(name = "group_url", nullable = false, columnDefinition = "TEXT")
    private String groupUrl;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, columnDefinition = "group_status")
    @Builder.Default
    private GroupStatus status = GroupStatus.ACTIVE;

    @Column(name = "poll_interval_seconds", nullable = false)
    @Builder.Default
    private Integer pollIntervalSeconds = 120;

    @Column(name = "max_posts_per_poll", nullable = false)
    @Builder.Default
    private Integer maxPostsPerPoll = 50;

    @Column(name = "last_polled_at")
    private OffsetDateTime lastPolledAt;

    @Column(name = "last_error", columnDefinition = "TEXT")
    private String lastError;

    @Column(name = "error_count", nullable = false)
    @Builder.Default
    private Integer errorCount = 0;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "added_by_user_id")
    private User addedByUser;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private OffsetDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private OffsetDateTime updatedAt;
}
