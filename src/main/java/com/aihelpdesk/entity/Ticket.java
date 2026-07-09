package com.aihelpdesk.entity;

import com.aihelpdesk.enums.Priority;
import com.aihelpdesk.enums.Status;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@RequiredArgsConstructor
@Table(name = "help_desk_tickets")
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ticketId;

    @Lob
    @Column(name = "issue_summary", nullable = false)
    private String issueSummary;

    @Column(name = "priority", nullable = false)
    @Enumerated(EnumType.STRING)
    private Priority priority;

    @Enumerated(EnumType.STRING)
    private Status status;

    private String userId;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    @Version
    private short version;


    @Override
    public String toString() {
        return "Ticket{" +
                "ticketId=" + ticketId +
                ", issueSummary='" + issueSummary + '\'' +
                ", priority='" + priority + '\'' +
                '}';
    }
}
