
package com.salesassistant.enquiry.dto.response;

import com.salesassistant.enquiry.entity.ReplyDraftStatus;
import java.time.LocalDateTime;

public class ApproveLeadResponse {

    private Long leadId;
    private Long draftId;
    private String finalReply;
    private ReplyDraftStatus status;
    private LocalDateTime approvedAt;
    private LocalDateTime sentAt;

    public ApproveLeadResponse(
            Long leadId,
            Long draftId,
            String finalReply,
            ReplyDraftStatus status,
            LocalDateTime approvedAt,
            LocalDateTime sentAt) {

        this.leadId = leadId;
        this.draftId = draftId;
        this.finalReply = finalReply;
        this.status = status;
        this.approvedAt = approvedAt;
        this.sentAt = sentAt;
    }

    public Long getLeadId() {
        return leadId;
    }

    public Long getDraftId() {
        return draftId;
    }

    public String getFinalReply() {
        return finalReply;
    }

    public ReplyDraftStatus getStatus() {
        return status;
    }

    public LocalDateTime getApprovedAt() {
        return approvedAt;
    }

    public LocalDateTime getSentAt() {
        return sentAt;
    }
}
