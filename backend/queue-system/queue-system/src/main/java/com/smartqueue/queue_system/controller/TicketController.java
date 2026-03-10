package com.smartqueue.queue_system.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.smartqueue.queue_system.entity.Ticket;
import com.smartqueue.queue_system.service.TicketService;

@RestController
@RequestMapping("/tickets")
@CrossOrigin(origins = "http://localhost:3000")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    // Book ticket
    @PostMapping
    public Ticket bookTicket(@RequestBody Ticket ticket) {
        return ticketService.bookTicket(ticket);
    }

    // Get all tickets
    @GetMapping
    public List<Ticket> getTickets() {
        return ticketService.getAllTickets();
    }
}