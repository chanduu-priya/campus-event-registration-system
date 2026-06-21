package com.campus.event.eventservice.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class EventDTO {
    private Long id;
    private String title;
    private String description;
    private LocalDateTime date;
    private String location;
    private String category;
    private String status;
    private Integer capacity;
    private Long organizerId;
}
