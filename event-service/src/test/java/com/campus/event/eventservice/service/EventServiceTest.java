package com.campus.event.eventservice.service;

import com.campus.event.eventservice.dto.EventDTO;
import com.campus.event.eventservice.entity.Event;
import com.campus.event.eventservice.repository.EventRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class EventServiceTest {

    @Mock
    private EventRepository repository;

    @InjectMocks
    private EventService eventService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void createEvent_Success() {

        EventDTO dto = new EventDTO();
        dto.setTitle("Test Event");
        dto.setDescription("Test Description");
        dto.setDate(LocalDateTime.now());
        dto.setLocation("Auditorium");
        dto.setCategory("Technology");
        dto.setCapacity(100);

        Event event = new Event();
        event.setId(1L);
        event.setTitle("Test Event");
        event.setDescription("Test Description");
        event.setDate(LocalDateTime.now());
        event.setLocation("Auditorium");
        event.setCategory("Technology");
        event.setStatus("UPCOMING");
        event.setCapacity(100);

        when(repository.save(any(Event.class))).thenReturn(event);

        EventDTO result = eventService.createEvent(dto, "ORGANIZER");

        assertNotNull(result);
        assertEquals("Test Event", result.getTitle());
    }

    @Test
    void getAllEvents_Success() {

        Event e1 = new Event();
        e1.setId(1L);

        Event e2 = new Event();
        e2.setId(2L);

        when(repository.findAll()).thenReturn(Arrays.asList(e1, e2));

        List<EventDTO> result = eventService.getAllEvents();

        assertNotNull(result);
    }

    @Test
    void getEventById_Success() {

        Event event = new Event();
        event.setId(1L);
        event.setTitle("Tech Fest");

        when(repository.findById(1L)).thenReturn(Optional.of(event));

        EventDTO result = eventService.getEventById(1L);

        assertNotNull(result);
        assertEquals("Tech Fest", result.getTitle());
    }

    @Test
    void deleteEvent_Success() {

        doNothing().when(repository).deleteById(1L);

        eventService.deleteEvent(1L, "ORGANIZER");

        verify(repository, times(1)).deleteById(1L);
    }
}