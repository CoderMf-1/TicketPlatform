package com.maccess.tickets.services;

import com.maccess.tickets.domain.entity.CreateEventRequest;
import com.maccess.tickets.domain.entity.Event;

import java.util.UUID;

public interface EventService {

   public Event createEvent(UUID organizerID , CreateEventRequest event);


}
