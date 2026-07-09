package com.aihelpdesk.tools;

import com.aihelpdesk.dto.TicketDto;
import com.aihelpdesk.entity.Ticket;
import com.aihelpdesk.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Slf4j
@Component
@RequiredArgsConstructor
public class TicketDatabaseTool {

    private final TicketRepository ticketRepository;

    @Tool(description = "this tool help to create new ticket in the database")
    public Ticket createTicketTool(@ToolParam(description = "Ticket Details ") TicketDto ticketDto) {
        try {
            log.info("crating new ticket in the database with details: " + ticketDto);
            Ticket ticket = new Ticket();
            ticket.setIssueSummary(ticketDto.getIssueSummary());
            ticket.setPriority(ticketDto.getPriority());
            ticket.setUserId(ticketDto.getUserId());
            return ticketRepository.save(ticket);
        } catch (Exception e) {
            log.error("error occurred while creating new ticket in the database: " + e.getMessage(), e);
        }
        return null;
    }

    @Tool(description = "this tool help to get all tickets in the database by userId")
    public List<Ticket> getTicketByUserId(@ToolParam(description = " user id , who's ticket is required  ") String userId) {
        try {
            log.info("Fetching tickets for userId: {}", userId);
            return ticketRepository.findTicketByUserId(userId);
        } catch (Exception e) {
            log.error("Error occurred while fetching tickets for userId {}: {}", userId, e.getMessage(), e);
            return new ArrayList<>();
        }
    }

    @Tool(description = "this tool help to update existing ticket in the database")
    public Ticket updateTicket(@ToolParam(description = "new ticket details with ticket id ") Ticket ticketDetails) {
        try {
            log.info("Updating ticket with id: {}", ticketDetails.getTicketId());
            Optional<Ticket> existingTicket = ticketRepository.findById(ticketDetails.getTicketId());
            if (existingTicket.isPresent()) {
                Ticket ticket = existingTicket.get();
                ticket.setIssueSummary(ticketDetails.getIssueSummary());
                ticket.setPriority(ticketDetails.getPriority());
                ticket.setUserId(ticketDetails.getUserId());
                return ticketRepository.save(ticket);
            }
            return null;
        } catch (Exception e) {
            log.error("Error occurred while updating ticket with id {}: {}", ticketDetails.getTicketId(), e.getMessage(), e);
            return null;
        }
    }

    @Tool(description = "this tool help to get all tickets in the database")
    public List<Ticket> getAllTickets() {
        try {
            log.info("Fetching all tickets from the database");
            return ticketRepository.findAll();
        } catch (Exception e) {
            log.error("Error occurred while fetching all tickets: {}", e.getMessage(), e);
            return new ArrayList<>();
        }
    }

    public Optional<Ticket> getTicketById(Long ticketId) {
        try {
            log.info("Fetching ticket with id: {}", ticketId);
            return ticketRepository.findById(ticketId);
        } catch (Exception e) {
            log.error("Error occurred while fetching ticket with id {}: {}", ticketId, e.getMessage(), e);
            return Optional.empty();
        }
    }

    public void deleteTicket(Long ticketId) {
        try {
            log.info("Deleting ticket with id: {}", ticketId);
            ticketRepository.deleteById(ticketId);
        } catch (Exception e) {
            log.error("Error occurred while deleting ticket with id {}: {}", ticketId, e.getMessage(), e);
        }
    }
}
