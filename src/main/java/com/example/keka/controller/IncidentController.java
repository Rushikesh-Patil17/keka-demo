package com.example.keka.controller;

import com.example.keka.model.dto.IncidentRequest;
import com.example.keka.model.dto.IncidentResponse;
import com.example.keka.model.entity.NotificationStatus;
import com.example.keka.service.IncidentService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@AllArgsConstructor
@RequestMapping("/api/v1/alert")
public class IncidentController {

    IncidentService incidentService;

    @PostMapping
    public ResponseEntity<IncidentResponse> create(@Valid @RequestBody IncidentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                incidentService.createIncident(request));
    }

    @GetMapping
    public ResponseEntity<List<IncidentResponse>> get(@RequestParam("status") NotificationStatus status) {

    }
}
