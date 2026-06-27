package com.maccess.tickets.mappers;

import com.maccess.tickets.domain.dtos.CreateEventRequestDto;
import com.maccess.tickets.domain.dtos.CreateEventResponseDto;
import com.maccess.tickets.domain.dtos.CreateTicketTypeRequestDto;
import com.maccess.tickets.domain.entity.CreateEventRequest;
import com.maccess.tickets.domain.entity.CreateTicketTypeRequest;
import com.maccess.tickets.domain.entity.Event;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface EventMappers {

    CreateTicketTypeRequest fromDto(CreateTicketTypeRequestDto dto);

    CreateEventRequest fromDto(CreateEventRequestDto dto);

    CreateEventResponseDto toDto(Event event);
}
