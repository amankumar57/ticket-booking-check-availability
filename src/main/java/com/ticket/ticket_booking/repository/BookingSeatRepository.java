package com.ticket.ticket_booking.repository;

import com.ticket.ticket_booking.entity.BookingSeat;
import com.ticket.ticket_booking.entity.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingSeatRepository extends JpaRepository<BookingSeat, Integer> {
    List<BookingSeat> findByBooking_Show_ShowIdAndBooking_BookingStatus(Integer showId, BookingStatus bookingStatus);
}
