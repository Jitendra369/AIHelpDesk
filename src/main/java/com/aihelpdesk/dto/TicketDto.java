package com.aihelpdesk.dto;

import com.aihelpdesk.enums.Priority;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TicketDto {

    private Long ticketId;
    private String issueSummary;
    private Priority priority;
    private String userId;
}
