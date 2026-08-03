package com.aplus.leadhunter.domain.entity;

import com.aplus.leadhunter.domain.enums.*;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.type.SqlTypes;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.Map;

@Entity
@Table(name = "leads")
@Getter @Setter @Builder
@NoArgsConstructor @AllArgsConstructor
public class Lead {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "raw_post_id", nullable = false, unique = true)
    private RawPost rawPost;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "group_id", nullable = false)
    private FacebookGroup group;

    // Contact info
    @Column(name = "contact_name", length = 255)
    private String contactName;

    @Column(name = "contact_phone", length = 50)
    private String contactPhone;

    @Column(name = "contact_location", length = 255)
    private String contactLocation;

    @Column(name = "city", length = 100)
    private String city;

    @Column(name = "area", length = 100)
    private String area;

    // Tuition details
    @Column(name = "subject", length = 255)
    private String subject;

    @Column(name = "board", length = 100)
    private String board;

    @Column(name = "class_grade", length = 50)
    private String classGrade;

    @Column(name = "budget", length = 100)
    private String budget;

    @Column(name = "budget_min", precision = 10, scale = 2)
    private BigDecimal budgetMin;

    @Column(name = "budget_max", precision = 10, scale = 2)
    private BigDecimal budgetMax;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, columnDefinition = "lead_mode")
    @Builder.Default
    private LeadMode mode = LeadMode.UNKNOWN;

    @Enumerated(EnumType.STRING)
    @Column(name = "gender_pref", nullable = false, columnDefinition = "lead_gender")
    @Builder.Default
    private LeadGender genderPref = LeadGender.UNKNOWN;

    @Column(name = "urgency_text", length = 255)
    private String urgencyText;

    @Column(name = "urgency_score")
    private Short urgencyScore;

    // Scoring
    @Column(name = "lead_score", nullable = false)
    private Short leadScore;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, columnDefinition = "lead_tier")
    private LeadTier tier;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "score_breakdown", columnDefinition = "jsonb")
    private String scoreBreakdown;

    // Workflow
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, columnDefinition = "lead_status")
    @Builder.Default
    private LeadStatus status = LeadStatus.NEW;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assigned_to")
    private User assignedTo;

    @Column(columnDefinition = "TEXT")
    private String notes;

    @CreationTimestamp
    @Column(name = "lead_detected_at", updatable = false)
    private OffsetDateTime leadDetectedAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private OffsetDateTime updatedAt;
}
