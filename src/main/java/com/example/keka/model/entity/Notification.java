package com.example.keka.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Notification")
@AllArgsConstructor
@Builder
@NoArgsConstructor
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    @Enumerated(EnumType.STRING)
    private Channel channel;

    private String providerCallId;

    private String lastError;

    @OneToOne(cascade = CascadeType.PERSIST, fetch = FetchType.LAZY)
    private Incident incident;
}
