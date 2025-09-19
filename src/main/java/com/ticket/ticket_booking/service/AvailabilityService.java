package com.ticket.ticket_booking.service;

import com.ticket.ticket_booking.dto.AvailabilityResponse;
import org.springframework.stereotype.Service;


public interface  AvailabilityService {

    AvailabilityResponse getAvailability(Integer showId);

}
