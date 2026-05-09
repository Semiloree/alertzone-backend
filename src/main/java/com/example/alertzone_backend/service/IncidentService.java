package com.example.alertzone_backend.service;



import com.example.alertzone_backend.dto.IncidentMessage;
import com.example.alertzone_backend.dto.IncidentRequest;
import com.example.alertzone_backend.model.*;
import com.example.alertzone_backend.repository.IncidentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class IncidentService {

    private final IncidentRepository incidentRepo;
    private final SimpMessagingTemplate messaging; // ← the WebSocket broadcaster

    public Incident create(IncidentRequest req, User reporter) {
        Incident inc = new Incident();
        inc.setTitle(req.getTitle());
        inc.setDescription(req.getDescription());
        inc.setCategory(Incident.Category.valueOf(req.getCategory()));
        inc.setSeverity(Incident.Severity.valueOf(req.getSeverity()));
        inc.setLatitude(req.getLatitude());
        inc.setLongitude(req.getLongitude());
        inc.setMediaUrls(req.getMediaUrls());
        inc.setReporter(reporter);
        Incident saved = incidentRepo.save(inc);

        // 🔴 BROADCAST to every connected browser instantly
        messaging.convertAndSend("/topic/incidents", toMessage(saved, "NEW_INCIDENT"));

        // 🔴 Extra alert channel for CRITICAL incidents
        if (saved.getSeverity() == Incident.Severity.CRITICAL) {
            messaging.convertAndSend("/topic/alerts", toMessage(saved, "CRITICAL_ALERT"));
        }

        return saved;
    }

    public List<Incident> getAll() {
        return incidentRepo.findAllByOrderByCreatedAtDesc();
    }

    public Incident getById(Long id) {
        return incidentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Incident not found"));
    }

    public Incident verify(Long id, Incident.Status status) {
        Incident inc = getById(id);
        inc.setStatus(status);
        Incident saved = incidentRepo.save(inc);

        // Broadcast status change so map markers update live
        messaging.convertAndSend("/topic/incidents", toMessage(saved, "STATUS_UPDATE"));
        return saved;
    }

    public void delete(Long id) {
        incidentRepo.deleteById(id);
    }

    // Helper: convert Incident → lightweight WebSocket message
    private IncidentMessage toMessage(Incident inc, String eventType) {
        return new IncidentMessage(
                inc.getId(),
                inc.getTitle(),
                inc.getCategory().name(),
                inc.getSeverity().name(),
                inc.getStatus().name(),
                inc.getLatitude(),
                inc.getLongitude(),
                inc.getReporter() != null ? inc.getReporter().getName() : "Anonymous",
                inc.getCreatedAt().toString(),
                eventType
        );
    }
}
