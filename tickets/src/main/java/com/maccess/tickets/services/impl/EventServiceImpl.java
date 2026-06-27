package com.maccess.tickets.services.impl;

import com.maccess.tickets.domain.entity.CreateEventRequest;
import com.maccess.tickets.domain.entity.Event;
import com.maccess.tickets.domain.entity.TicketType;
import com.maccess.tickets.domain.entity.User;
import com.maccess.tickets.exception.UserNotFoundException;
import com.maccess.tickets.repository.EventRepository;
import com.maccess.tickets.repository.UserRepository;
import com.maccess.tickets.services.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EventServiceImpl implements EventService {

    private final UserRepository userRepository;
    private final EventRepository eventRepository;

    @Override
    public Event createEvent(UUID organizerID, CreateEventRequest event) {
        User orgnizer = userRepository.findById(organizerID)
                .orElseThrow(() -> new UserNotFoundException(
                        String.format("User With '%s' not found", organizerID)));

        List<TicketType> ticketTypesToCreate = event.getTicketTypes().stream().map(
                ticketType -> {
                    TicketType ticketTypeToCreate = new TicketType();
                    ticketTypeToCreate.setName(ticketType.getName());
                    ticketTypeToCreate.setPrice(ticketType.getPrice());
                    ticketTypeToCreate.setDescription(ticketType.getDescription());
                    ticketTypeToCreate.setTotalAvailable(ticketType.getTotalAvailable());
                    return ticketTypeToCreate;
                }
        ).toList();

        Event eventToCreate = new Event();
        eventToCreate.setName(event.getName());
        eventToCreate.setStart(event.getStart());
        eventToCreate.setEnd(event.getEnd());
        eventToCreate.setVenue(event.getVenue());
        eventToCreate.setSalesStart(event.getSalesStart());
        eventToCreate.setSalesEnd(event.getSalesEnd());
        eventToCreate.setStatus(event.getStatus());
        eventToCreate.setOrganizer(orgnizer);
        eventToCreate.setTicketTypes(ticketTypesToCreate);

        return eventRepository.save(eventToCreate);
    }
}
