package com.example.alertzone_backend.model;


import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@Entity
@Table(name = "incidents")
public class Incident {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    private Category category;

    @Enumerated(EnumType.STRING)
    private Severity severity;

    @Column(nullable = false)
    private Double latitude;

    @Column(nullable = false)
    private Double longitude;

    @Enumerated(EnumType.STRING)
    private Status status = Status.PENDING;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User reporter;

    @ElementCollection
    @CollectionTable(name = "incident_media",
            joinColumns = @JoinColumn(name = "incident_id"))
    @Column(name = "media_url")
    private List<String> mediaUrls;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

    public enum Category { INSECURITY, ROAD_HAZARD, EMERGENCY, OUTAGE, OTHER }
    public enum Severity  { LOW, MODERATE, HIGH, CRITICAL }
    public enum Status    { PENDING, VERIFIED, REJECTED }
}