package com.ticket.ticket_booking.controller;

import com.ticket.ticket_booking.dto.AvailabilityResponse;
import com.ticket.ticket_booking.service.AvailabilityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/shows")
public class AvailabilityController {

    @Autowired
    private AvailabilityService availabilityService;

    @GetMapping("/{showId}/availability")
    public AvailabilityResponse getAvailability(@PathVariable Integer showId) {
        return availabilityService.getAvailability(showId);
    }
}
