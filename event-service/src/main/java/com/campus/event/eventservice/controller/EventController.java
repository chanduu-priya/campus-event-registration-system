package com.campus.event.eventservice.controller;

import com.campus.event.eventservice.dto.EventDTO;
import com.campus.event.eventservice.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/events")
public class EventController {

    @Autowired
    private EventService service;

    @PostMapping
    public ResponseEntity<EventDTO> createEvent(
            @RequestBody EventDTO eventDTO,
            @RequestHeader(value = "userRole", required = false) String role) {

        return ResponseEntity.ok(service.createEvent(eventDTO, role));
    }

    @GetMapping
    public ResponseEntity<List<EventDTO>> getAllEvents() {
        return ResponseEntity.ok(service.getAllEvents());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EventDTO> getEventById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getEventById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EventDTO> updateEvent(
            @PathVariable Long id,
            @RequestBody EventDTO eventDTO,
            @RequestHeader(value = "userRole", required = false) String role) {

        return ResponseEntity.ok(service.updateEvent(id, eventDTO, role));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEvent(
            @PathVariable Long id,
            @RequestHeader(value = "userRole", required = false) String role) {

        service.deleteEvent(id, role);

        return ResponseEntity.ok("Event deleted successfully");
    }
}