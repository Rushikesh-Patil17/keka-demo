package com.example.keka.model.dto;

import com.example.keka.model.entity.IncidentStatus;
import com.example.keka.model.entity.Severity;
import lombok.*;

import java.time.Instant;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
@Getter
public class IncidentResponse {

    private String serviceId;
    private Severity severity;
    private String title;
    private String description;
    private IncidentStatus status;
    private Instant timestamp;
    private Notification notification;
}
