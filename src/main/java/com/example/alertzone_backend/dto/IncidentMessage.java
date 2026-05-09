package com.example.alertzone_backend.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class IncidentMessage {
    private Long id;
    private String title;
    private String category;
    private String severity;
    private String status;
    private Double latitude;
    private Double longitude;
    private String reporterName;
    private String createdAt;
    private String eventType;  // "NEW_INCIDENT" or "STATUS_UPDATE"
}