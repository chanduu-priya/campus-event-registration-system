package com.campus.event.registrationservice.repository;

import com.campus.event.registrationservice.entity.Registration;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RegistrationRepository extends JpaRepository<Registration, Long> {
    List<Registration> findByStudentUsername(String studentUsername);
    List<Registration> findByEventId(Long eventId);
    Optional<Registration> findByEventIdAndStudentUsername(Long eventId, String studentUsername);
}
