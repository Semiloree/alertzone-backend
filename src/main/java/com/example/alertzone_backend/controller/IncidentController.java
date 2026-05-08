package com.example.alertzone_backend.controller;


import com.example.alertzone_backend.dto.IncidentRequest;
import com.example.alertzone_backend.model.*;
import com.example.alertzone_backend.service.IncidentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/incidents")
@RequiredArgsConstructor
public class IncidentController {

    private final IncidentService incidentService;

    // PUBLIC — anyone can view incidents on the map
    @GetMapping
    public ResponseEntity<List<Incident>> getAll() {
        return ResponseEntity.ok(incidentService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Incident> getOne(@PathVariable Long id) {
        return ResponseEntity.ok(incidentService.getById(id));
    }

    // AUTHENTICATED — must be logged in to report
    @PostMapping
    public ResponseEntity<Incident> create(
            @RequestBody IncidentRequest req,
            @AuthenticationPrincipal User currentUser) {
        return ResponseEntity.ok(incidentService.create(req, currentUser));
    }

    // ADMIN ONLY — verify or reject a report
    @PatchMapping("/{id}/status")
    public ResponseEntity<Incident> updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {
        return ResponseEntity.ok(
                incidentService.verify(id, Incident.Status.valueOf(status)));
    }

    // ADMIN ONLY — delete a report
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        incidentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}