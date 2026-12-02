package com.example.keka.model.dto;

import com.example.keka.model.entity.Channel;
import com.example.keka.model.entity.IncidentStatus;
import com.example.keka.model.entity.NotificationStatus;
import com.example.keka.model.entity.Severity;
import lombok.*;

import java.time.Instant;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
@Getter
public class Notification {

    private Channel channel;
    private NotificationStatus status;
    private String providerCallId;
    private String lastError;
}
