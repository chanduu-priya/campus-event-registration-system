package com.campus.event.eventservice.service;

import com.campus.event.eventservice.dto.EventDTO;
import com.campus.event.eventservice.entity.Event;
import com.campus.event.eventservice.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EventService {

    @Autowired
    private EventRepository repository;

    public EventDTO createEvent(EventDTO dto, String role) {

        Event event = mapToEntity(dto);

        event.setStatus("UPCOMING");

        event = repository.save(event);

        return mapToDTO(event);
    }

    public List<EventDTO> getAllEvents() {

        EventDTO event1 = new EventDTO();
        event1.setId(1L);
        event1.setTitle("Tech Fest 2026");
        event1.setDescription("Annual technical fest with coding competitions");
        event1.setDate(LocalDateTime.now().plusDays(5));
        event1.setLocation("Main Auditorium");
        event1.setCategory("Technology");
        event1.setStatus("UPCOMING");
        event1.setCapacity(200);

        EventDTO event2 = new EventDTO();
        event2.setId(2L);
        event2.setTitle("Cultural Night");
        event2.setDescription("Music, dance and drama performances");
        event2.setDate(LocalDateTime.now().plusDays(10));
        event2.setLocation("Open Air Theatre");
        event2.setCategory("Cultural");
        event2.setStatus("UPCOMING");
        event2.setCapacity(500);

        EventDTO event3 = new EventDTO();
        event3.setId(3L);
        event3.setTitle("AI Workshop");
        event3.setDescription("Hands-on workshop on Artificial Intelligence");
        event3.setDate(LocalDateTime.now().plusDays(3));
        event3.setLocation("Lab 301");
        event3.setCategory("Workshop");
        event3.setStatus("UPCOMING");
        event3.setCapacity(100);

        EventDTO event4 = new EventDTO();
        event4.setId(4L);
        event4.setTitle("Sports Meet");
        event4.setDescription("Inter-department sports competition");
        event4.setDate(LocalDateTime.now().plusDays(15));
        event4.setLocation("College Ground");
        event4.setCategory("Sports");
        event4.setStatus("UPCOMING");
        event4.setCapacity(300);

        EventDTO event5 = new EventDTO();
        event5.setId(5L);
        event5.setTitle("Startup Expo");
        event5.setDescription("Startup ideas and innovation showcase");
        event5.setDate(LocalDateTime.now().plusDays(20));
        event5.setLocation("Seminar Hall");
        event5.setCategory("Business");
        event5.setStatus("UPCOMING");
        event5.setCapacity(150);

        EventDTO event6 = new EventDTO();
        event6.setId(6L);
        event6.setTitle("Hackathon 2026");
        event6.setDescription("24-hour coding hackathon");
        event6.setDate(LocalDateTime.now().plusDays(25));
        event6.setLocation("Innovation Center");
        event6.setCategory("Hackathon");
        event6.setStatus("UPCOMING");
        event6.setCapacity(250);

        return List.of(event1, event2, event3, event4, event5, event6);
    }

    public EventDTO getEventById(Long id) {

        Event event = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found"));

        return mapToDTO(event);
    }

    public EventDTO updateEvent(Long id, EventDTO dto, String role) {

        Event event = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found"));

        event.setTitle(dto.getTitle());
        event.setDescription(dto.getDescription());
        event.setDate(dto.getDate());
        event.setLocation(dto.getLocation());
        event.setCategory(dto.getCategory());
        event.setStatus(dto.getStatus());
        event.setCapacity(dto.getCapacity());

        repository.save(event);

        return mapToDTO(event);
    }

    public void deleteEvent(Long id, String role) {

        repository.deleteById(id);
    }

    private Event mapToEntity(EventDTO dto) {

        Event event = new Event();

        event.setId(dto.getId());
        event.setTitle(dto.getTitle());
        event.setDescription(dto.getDescription());
        event.setDate(dto.getDate());
        event.setLocation(dto.getLocation());
        event.setCategory(dto.getCategory());
        event.setStatus(dto.getStatus());
        event.setCapacity(dto.getCapacity());
        event.setOrganizerId(dto.getOrganizerId());

        return event;
    }

    private EventDTO mapToDTO(Event event) {

        EventDTO dto = new EventDTO();

        dto.setId(event.getId());
        dto.setTitle(event.getTitle());
        dto.setDescription(event.getDescription());
        dto.setDate(event.getDate());
        dto.setLocation(event.getLocation());
        dto.setCategory(event.getCategory());
        dto.setStatus(event.getStatus());
        dto.setCapacity(event.getCapacity());
        dto.setOrganizerId(event.getOrganizerId());

        return dto;
    }
}