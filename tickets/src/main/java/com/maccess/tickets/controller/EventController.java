package com.maccess.tickets.controller;

import com.maccess.tickets.domain.dtos.CreateEventRequestDto;
import com.maccess.tickets.domain.dtos.CreateEventResponseDto;
import com.maccess.tickets.domain.entity.CreateEventRequest;
import com.maccess.tickets.domain.entity.Event;
import com.maccess.tickets.mappers.EventMappers;
import com.maccess.tickets.services.EventService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping(value = "/api/v1/events")
@RequiredArgsConstructor
public class EventController {

    private final EventMappers eventMappers;
    private final EventService eventService;

    @GetMapping("/test")
    public String getMessage(){
        return "hello prem";
    }

    @PostMapping
    public ResponseEntity<CreateEventResponseDto> createEvent(
            @AuthenticationPrincipal Jwt jwt,
            @Valid @RequestBody CreateEventRequestDto eventRequestDto) {

        CreateEventRequest createEventRequest = eventMappers.fromDto(eventRequestDto);
        UUID userId = UUID.fromString(jwt.getSubject());
        Event createdEvent = eventService.createEvent(userId, createEventRequest);
        CreateEventResponseDto creteEventResponseDto = eventMappers.toDto(createdEvent);
        return new ResponseEntity<>(creteEventResponseDto, HttpStatus.CREATED);
    }
}
