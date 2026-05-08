package com.example.alertzone_backend.repository;


import com.example.alertzone_backend.model.Incident;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface IncidentRepository extends JpaRepository<Incident, Long> {
    List<Incident> findAllByOrderByCreatedAtDesc();
    List<Incident> findByCategory(Incident.Category category);
    List<Incident> findByStatus(Incident.Status status);
}