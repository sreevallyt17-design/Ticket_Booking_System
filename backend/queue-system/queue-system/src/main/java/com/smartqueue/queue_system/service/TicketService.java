package com.smartqueue.queue_system.service;

import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

import com.smartqueue.queue_system.entity.Ticket;
import com.smartqueue.queue_system.repository.TicketRepository;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;

    public TicketService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    // Book movie ticket
    public Ticket bookTicket(Ticket ticket) {

        ticket.setBookingTime(LocalDateTime.now());

        return ticketRepository.save(ticket);
    }

    // Get all booked tickets
    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }
}