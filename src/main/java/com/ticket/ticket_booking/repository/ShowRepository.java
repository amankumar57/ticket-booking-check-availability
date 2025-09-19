package com.ticket.ticket_booking.repository;

import com.ticket.ticket_booking.entity.Show;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ShowRepository extends JpaRepository<Show, Integer> {

    @Query("SELECT s FROM Show s JOIN FETCH s.screen WHERE s.showId = :showId")
    Show findByShowIdWithScreen(@Param("showId") Integer showId);
}
