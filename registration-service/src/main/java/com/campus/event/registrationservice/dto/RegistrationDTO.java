package com.campus.event.registrationservice.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class RegistrationDTO {
    private Long id;
    private Long eventId;
    private String studentUsername;
    private LocalDateTime registrationDate;
    private String status;
}
