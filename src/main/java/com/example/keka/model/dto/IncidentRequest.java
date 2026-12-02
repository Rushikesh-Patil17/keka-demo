package com.example.keka.model.dto;

import com.example.keka.model.entity.Severity;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.Instant;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
@Getter
public class IncidentRequest {
    // not validations are added.
    @NotNull
    private String serviceId;

    private Severity severity;
    private String title;
    private String description;
    private String dedupKey;
    private Instant timestamp;
}
