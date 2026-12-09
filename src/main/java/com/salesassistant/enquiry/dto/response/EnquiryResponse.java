
package com.salesassistant.enquiry.dto.response;

import com.salesassistant.enquiry.entity.EnquiryChannel;
import com.salesassistant.enquiry.entity.EnquiryStatus;

import java.time.LocalDateTime;

public class EnquiryResponse {

    private Long id;
    private String rawText;
    private EnquiryChannel channel;
    private EnquiryStatus status;
    private LocalDateTime createdAt;

    public EnquiryResponse(Long id, String rawText,
                           EnquiryChannel channel,
                           EnquiryStatus status,
                           LocalDateTime createdAt) {
        this.id = id;
        this.rawText = rawText;
        this.channel = channel;
        this.status = status;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public String getRawText() {
        return rawText;
    }

    public EnquiryChannel getChannel() {
        return channel;
    }

    public EnquiryStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}

