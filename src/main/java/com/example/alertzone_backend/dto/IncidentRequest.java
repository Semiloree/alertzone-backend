package com.example.alertzone_backend.dto;

import lombok.Data;
import java.util.List;

@Data
public class IncidentRequest {
    private String title;
    private String description;
    private String category;
    private String severity;
    private Double latitude;
    private Double longitude;
    private List<String> mediaUrls;
}