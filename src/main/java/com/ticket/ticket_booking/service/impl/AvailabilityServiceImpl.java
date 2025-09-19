package com.ticket.ticket_booking.service.impl;

import com.ticket.ticket_booking.dto.AvailabilityResponse;
import com.ticket.ticket_booking.entity.BookingSeat;
import com.ticket.ticket_booking.entity.BookingStatus;
import com.ticket.ticket_booking.entity.Seat;
import com.ticket.ticket_booking.entity.Show;
import com.ticket.ticket_booking.repository.BookingSeatRepository;
import com.ticket.ticket_booking.repository.SeatRepository;
import com.ticket.ticket_booking.repository.ShowRepository;
import com.ticket.ticket_booking.service.AvailabilityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class AvailabilityServiceImpl implements AvailabilityService {

    @Autowired
    private ShowRepository showRepository;

    @Autowired
    private SeatRepository seatRepository;

    @Autowired
    private BookingSeatRepository bookingSeatRepository;


    public AvailabilityResponse getAvailability(Integer showId) {


        Show show = showRepository.findById(showId)
                .orElseThrow(() -> new RuntimeException("Show not found"));



        List<Seat> allSeats = seatRepository.findByScreen_ScreenId(show.getScreen().getScreenId());


        List<BookingSeat> bookedSeatsList = bookingSeatRepository
                .findByBooking_Show_ShowIdAndBooking_BookingStatus(showId, BookingStatus.BOOKED);


        Set<Integer> bookedSeatIds = bookedSeatsList.stream()
                .map(bs -> bs.getSeat().getSeatId())
                .collect(Collectors.toSet());

        Map<String, AvailabilityResponse.SeatStats> breakdown = new HashMap<>();


        for (Seat seat : allSeats) {
            String type = seat.getSeatType();
            breakdown.putIfAbsent(type, new AvailabilityResponse.SeatStats());

            AvailabilityResponse.SeatStats stats = breakdown.get(type);
            stats.setTotal(Optional.ofNullable(stats.getTotal()).orElse(0) + 1);

            if (bookedSeatIds.contains(seat.getSeatId())) {
                stats.setBooked(Optional.ofNullable(stats.getBooked()).orElse(0) + 1);
            }
        }


        breakdown.forEach((type, stats) -> {
            stats.setBooked(Optional.ofNullable(stats.getBooked()).orElse(0));
            stats.setAvailable(stats.getTotal() - stats.getBooked());
        });

        int totalSeats = allSeats.size();
        int bookedSeats = bookedSeatIds.size();
        int availableSeats = totalSeats - bookedSeats;


        AvailabilityResponse response = new AvailabilityResponse();
        response.setShowId(show.getShowId());
        response.setShowName(show.getMovieName());
        response.setScreenName(show.getScreen().getScreenName());
        response.setTotalSeats(totalSeats);
        response.setBookedSeats(bookedSeats);
        response.setAvailableSeats(availableSeats);
        response.setSeatBreakdown(breakdown);

        return response;
    }
}
