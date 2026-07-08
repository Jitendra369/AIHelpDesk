package com.aihelpdesk.service;

import com.aihelpdesk.entity.Ticket;
import com.aihelpdesk.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TicketService {

    private final TicketRepository ticketRepository;

    // Create a new ticket
    public Ticket createTicket(Ticket ticket) {
        return ticketRepository.save(ticket);
    }

    // Get all tickets
    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }

    // Get ticket by ID
    public Optional<Ticket> getTicketById(Long ticketId) {
        return ticketRepository.findById(ticketId);
    }

    // Update ticket
    public Ticket updateTicket(Long ticketId, Ticket ticketDetails) {
        Optional<Ticket> existingTicket = ticketRepository.findById(ticketId);
        if (existingTicket.isPresent()) {
            Ticket ticket = existingTicket.get();
            ticket.setIssueSummary(ticketDetails.getIssueSummary());
            ticket.setPriority(ticketDetails.getPriority());
            return ticketRepository.save(ticket);
        }
        return null;
    }

    // Delete ticket by ID
    public void deleteTicket(Long ticketId) {
        ticketRepository.deleteById(ticketId);
    }
}
