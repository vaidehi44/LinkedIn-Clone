package com.linkedin.connection_service.controller;

import com.linkedin.connection_service.entity.Person;
import com.linkedin.connection_service.service.ConnectionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/core")
@RequiredArgsConstructor
public class ConnectionController {

    private final ConnectionService connectionService;

    @GetMapping("/{userId}")
    public ResponseEntity<List<Person>> getFirstConnections(@PathVariable Long userId) {
        return new ResponseEntity<>(connectionService.getFirstConnections(userId), HttpStatus.OK);
    }
}
