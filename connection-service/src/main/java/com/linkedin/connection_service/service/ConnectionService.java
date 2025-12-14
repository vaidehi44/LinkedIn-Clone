package com.linkedin.connection_service.service;

import com.linkedin.connection_service.auth.UserContextHolder;
import com.linkedin.connection_service.entity.Person;
import com.linkedin.connection_service.repository.PersonRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ConnectionService {

    private final PersonRepository personRepository;

    public List<Person> getFirstConnections() {
        Long userId = UserContextHolder.getCurrentUserId();
        log.info("Getting first connections for user {}", userId);

        return personRepository.getFirstDegreeConnections(userId);
    }
}
