
package com.salesassistant.enquiry.dto.response;

import com.salesassistant.enquiry.entity.FollowUpTask;
import com.salesassistant.enquiry.entity.FollowUpStatus;

import java.time.LocalDateTime;

public class FollowUpTaskResponse {

    private Long id;
    private Long leadId;
    private LocalDateTime dueDate;
    private FollowUpStatus status;
    private String notes;
    private LocalDateTime createdAt;

    public FollowUpTaskResponse(FollowUpTask task) {
        this.id = task.getId();
        this.leadId = task.getLead().getId();
        this.dueDate = task.getDueDate();
        this.status = task.getStatus();
        this.notes = task.getNotes();
        this.createdAt = task.getCreatedAt();
    }

    public Long getId() {
        return id;
    }

    public Long getLeadId() {
        return leadId;
    }

    public LocalDateTime getDueDate() {
        return dueDate;
    }

    public FollowUpStatus getStatus() {
        return status;
    }

    public String getNotes() {
        return notes;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
