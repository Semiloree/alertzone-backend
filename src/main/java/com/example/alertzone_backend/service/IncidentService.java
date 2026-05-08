package com.example.alertzone_backend.service;


import com.example.alertzone_backend.dto.IncidentRequest;
import com.example.alertzone_backend.model.*;
import com.example.alertzone_backend.repository.IncidentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class IncidentService {

    private final IncidentRepository incidentRepo;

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
        return incidentRepo.save(inc);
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
        return incidentRepo.save(inc);
    }

    public void delete(Long id) {
        incidentRepo.deleteById(id);
    }
}