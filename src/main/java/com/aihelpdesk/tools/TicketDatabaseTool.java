package com.aihelpdesk.tools;

import com.aihelpdesk.dto.TicketDto;
import com.aihelpdesk.entity.Ticket;
import com.aihelpdesk.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class TicketDatabaseTool {

    private final TicketRepository ticketRepository;

    @Tool(description = "this tool help to create new ticket in the database")
    public Ticket createTicketTool(@ToolParam(description = "Ticket Details ") TicketDto ticketDto) {
        Ticket ticket = new Ticket();
        ticket.setIssueSummary(ticketDto.getIssueSummary());
        ticket.setPriority(ticketDto.getPriority());
        ticket.setUserId(ticketDto.getUserId());
        return ticketRepository.save(ticket);
    }

    @Tool(description = "this tool help to get all tickets in the database by userId")
    public List<Ticket> getTicketByUserId(@ToolParam(description = " user id , who's ticket is required  ") String userId) {
        return ticketRepository.findTicketByUserId(userId);
    }

    @Tool(description = "this tool help to update existing ticket in the database")
    public Ticket updateTicket(@ToolParam(description = "new ticket details with ticket id ") Ticket ticketDetails) {
        Optional<Ticket> existingTicket = ticketRepository.findById(ticketDetails.getTicketId());
        if (existingTicket.isPresent()) {
            Ticket ticket = existingTicket.get();
            ticket.setIssueSummary(ticketDetails.getIssueSummary());
            ticket.setPriority(ticketDetails.getPriority());
            ticket.setUserId(ticketDetails.getUserId());
            return ticketRepository.save(ticket);
        }
        return null;
    }

    @Tool(description = "this tool help to get all tickets in the database")
    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }

    public Optional<Ticket> getTicketById(Long ticketId) {
        return ticketRepository.findById(ticketId);
    }

    public void deleteTicket(Long ticketId) {
        ticketRepository.deleteById(ticketId);
    }
}
