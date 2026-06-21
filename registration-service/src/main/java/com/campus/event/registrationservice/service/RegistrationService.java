package com.campus.event.registrationservice.service;

import com.campus.event.registrationservice.dto.RegistrationDTO;
import com.campus.event.registrationservice.entity.Registration;
import com.campus.event.registrationservice.repository.RegistrationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class RegistrationService {

    @Autowired
    private RegistrationRepository repository;

    @Autowired
    private WebClient.Builder webClientBuilder;

    public RegistrationDTO registerForEvent(Long eventId, String studentUsername, String role) {

        Optional<Registration> existing =
                repository.findByEventIdAndStudentUsername(eventId, studentUsername);

        if (existing.isPresent()
                && "CONFIRMED".equals(existing.get().getStatus())) {

            throw new RuntimeException("Already registered for this event");
        }

        Registration registration = existing.orElse(new Registration());

        registration.setEventId(eventId);
        registration.setStudentUsername(studentUsername);
        registration.setRegistrationDate(LocalDateTime.now());
        registration.setStatus("CONFIRMED");

        registration = repository.save(registration);

        try {

            webClientBuilder.build()
                    .post()
                    .uri("http://localhost:8080/api/v1/notifications")
                    .bodyValue(
                            new NotificationRequest(
                                    studentUsername,
                                    "Successfully registered for event " + eventId
                            )
                    )
                    .retrieve()
                    .bodyToMono(Void.class)
                    .subscribe();

        } catch (Exception ignored) {
        }

        return mapToDTO(registration);
    }

    public void cancelRegistration(Long registrationId, String studentUsername) {

        Registration registration = repository.findById(registrationId)
                .orElseThrow(() ->
                        new RuntimeException("Registration not found"));

        registration.setStatus("CANCELLED");

        repository.save(registration);
    }

    public List<RegistrationDTO> getMyRegistrations(String studentUsername) {

        return repository.findByStudentUsername(studentUsername)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public List<RegistrationDTO> getEventParticipants(Long eventId, String role) {

        return repository.findByEventId(eventId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    private RegistrationDTO mapToDTO(Registration r) {

        RegistrationDTO dto = new RegistrationDTO();

        dto.setId(r.getId());
        dto.setEventId(r.getEventId());
        dto.setStudentUsername(r.getStudentUsername());
        dto.setRegistrationDate(r.getRegistrationDate());
        dto.setStatus(r.getStatus());

        return dto;
    }

    public static class NotificationRequest {

        public String userId;
        public String message;

        public NotificationRequest(String userId, String message) {

            this.userId = userId;
            this.message = message;
        }
    }
}