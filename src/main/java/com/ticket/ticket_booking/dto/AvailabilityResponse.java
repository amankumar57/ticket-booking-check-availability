package com.ticket.ticket_booking.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AvailabilityResponse {

    private Integer showId;
    private String showName;
    private String screenName;
    private Integer totalSeats;
    private Integer bookedSeats;
    private Integer availableSeats;
    private Map<String, SeatStats> seatBreakdown;


    public static class SeatStats {
        private Integer total;
        private Integer booked;
        private Integer available;

        public Integer getTotal() {
            return total;
        }

        public void setTotal(Integer total) {
            this.total = total;
        }

        public Integer getBooked() {
            return booked;
        }

        public void setBooked(Integer booked) {
            this.booked = booked;
        }

        public Integer getAvailable() {
            return available;
        }

        public void setAvailable(Integer available) {
            this.available = available;
        }
    }
}


