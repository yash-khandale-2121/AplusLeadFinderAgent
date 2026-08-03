package com.aplus.leadhunter.domain.entity;

import com.aplus.leadhunter.domain.enums.RawPostStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "raw_posts")
@Getter @Setter @Builder
@NoArgsConstructor @AllArgsConstructor
public class RawPost {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "group_id", nullable = false)
    private FacebookGroup group;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "session_id")
    private MonitoringSession session;

    @Column(name = "post_hash", nullable = false, unique = true, length = 64)
    private String postHash;

    @Column(name = "facebook_post_id", length = 100)
    private String facebookPostId;

    @Column(name = "author_name", length = 255)
    private String authorName;

    @Column(name = "author_profile_url", columnDefinition = "TEXT")
    private String authorProfileUrl;

    @Column(name = "post_text", nullable = false, columnDefinition = "TEXT")
    private String postText;

    @Column(name = "post_url", columnDefinition = "TEXT")
    private String postUrl;

    @Column(name = "image_urls", columnDefinition = "TEXT[]")
    private String[] imageUrls;

    @Column(name = "posted_at")
    private OffsetDateTime postedAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, columnDefinition = "raw_post_status")
    @Builder.Default
    private RawPostStatus status = RawPostStatus.PENDING;

    @Column(name = "ai_confidence", precision = 5, scale = 4)
    private BigDecimal aiConfidence;

    @Column(name = "processing_error", columnDefinition = "TEXT")
    private String processingError;

    @Column(name = "processed_at")
    private OffsetDateTime processedAt;

    @CreationTimestamp
    @Column(name = "scraped_at", updatable = false)
    private OffsetDateTime scrapedAt;
}
