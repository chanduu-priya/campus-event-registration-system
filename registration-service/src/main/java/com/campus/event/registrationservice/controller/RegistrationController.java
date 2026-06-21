package com.campus.event.registrationservice.controller;

import com.campus.event.registrationservice.dto.RegistrationDTO;
import com.campus.event.registrationservice.service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/registrations")
public class RegistrationController {

    @Autowired
    private RegistrationService service;

    @PostMapping("/{eventId}")
    public ResponseEntity<RegistrationDTO> register(
            @PathVariable Long eventId,
            @RequestHeader(value = "loggedInUser", required = false) String user,
            @RequestHeader(value = "userRole", required = false) String role) {
        return new ResponseEntity<>(service.registerForEvent(eventId, user, role), HttpStatus.CREATED);
    }

    @DeleteMapping("/{registrationId}")
    public ResponseEntity<String> cancel(
            @PathVariable Long registrationId,
            @RequestHeader(value = "loggedInUser", required = false) String user) {
        service.cancelRegistration(registrationId, user);
        return ResponseEntity.ok("Registration cancelled");
    }

    @GetMapping("/my")
    public ResponseEntity<List<RegistrationDTO>> getMyRegistrations(
            @RequestHeader(value = "loggedInUser", required = false) String user) {
        return ResponseEntity.ok(service.getMyRegistrations(user));
    }

    @GetMapping("/event/{eventId}")
    public ResponseEntity<List<RegistrationDTO>> getParticipants(
            @PathVariable Long eventId,
            @RequestHeader(value = "userRole", required = false) String role) {
        return ResponseEntity.ok(service.getEventParticipants(eventId, role));
    }
}
