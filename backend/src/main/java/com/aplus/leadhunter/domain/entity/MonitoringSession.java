package com.aplus.leadhunter.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.OffsetDateTime;

@Entity
@Table(name = "monitoring_sessions")
@Getter @Setter @Builder
@NoArgsConstructor @AllArgsConstructor
public class MonitoringSession {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "group_id", nullable = false)
    private FacebookGroup group;

    @CreationTimestamp
    @Column(name = "started_at", updatable = false)
    private OffsetDateTime startedAt;

    @Column(name = "ended_at")
    private OffsetDateTime endedAt;

    @Column(name = "posts_scraped", nullable = false)
    @Builder.Default
    private Integer postsScraped = 0;

    @Column(name = "posts_new", nullable = false)
    @Builder.Default
    private Integer postsNew = 0;

    @Column(name = "leads_found", nullable = false)
    @Builder.Default
    private Integer leadsFound = 0;

    @Column(nullable = false, length = 50)
    @Builder.Default
    private String status = "RUNNING";

    @Column(name = "error_message", columnDefinition = "TEXT")
    private String errorMessage;
}
