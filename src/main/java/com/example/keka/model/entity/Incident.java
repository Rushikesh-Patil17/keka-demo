package com.example.keka.model.entity;


import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "Incident")
@AllArgsConstructor
@Builder
@Getter
@Setter
public class Incident {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    private String serviceId;

    @Enumerated(EnumType.STRING)
    private Severity severity;

    @Column(length = 255)
    private String title;

    @Column(length = 255)
    private String description;

    @Column(unique = true)
    private String dedupKey;

    @Enumerated(EnumType.STRING)
    private IncidentStatus status;

    @OneToOne(mappedBy = "incident")
    private Notification notification;

    private Instant timestamp;

    private Instant createdAt;
}
