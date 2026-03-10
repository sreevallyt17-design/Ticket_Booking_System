package com.smartqueue.queue_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.smartqueue.queue_system.entity.Ticket;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

}