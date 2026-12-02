package com.example.keka.service;

import com.example.keka.model.dto.IncidentRequest;
import com.example.keka.model.dto.IncidentResponse;
import com.example.keka.model.entity.Incident;
import com.example.keka.model.entity.IncidentStatus;
import com.example.keka.model.entity.Notification;
import com.example.keka.model.entity.Severity;
import com.example.keka.repository.IncidentRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
@AllArgsConstructor
@NoArgsConstructor
@Slf4j
public class IncidentService {

    IncidentRepository repository;
    Notification notificationRepository;

    @Transactional
    public IncidentResponse createIncident(IncidentRequest request) {
        // logging

        // validations

        Incident incident = Incident.builder()
                .serviceId(request.getServiceId())
                .severity(request.getSeverity())
                .title(request.getTitle())
                .description(request.getDescription())
                .status(IncidentStatus.TRIGGERED)
                .createdAt(Instant.now())
                .timestamp(request.getTimestamp())
                .build();

        // create the notification based on the severity
        // trigger the notification

        if (incident.getSeverity() == Severity.CRITICAL) {
            log.info("Sending the notification for the external API.");
            // if there is any error from the upstream
            // depending on the error code from the upstream system we can parse the error code and response
            // and save it
            // client call to external service
        } else if (incident.getSeverity() == Severity.WARNING) {
            // save the notification
        }

        // mappers from entity to DTO
        // should not return the entity classes to controller
        return null;
    }
}
