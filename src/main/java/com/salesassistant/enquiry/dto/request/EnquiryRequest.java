
package com.salesassistant.enquiry.dto.request;

import com.salesassistant.enquiry.entity.EnquiryChannel;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class EnquiryRequest {

    @NotBlank(message = "Enquiry message is required")
    private String rawText;

    @NotNull(message = "Enquiry channel is required")
    private EnquiryChannel channel;

    public String getRawText() {
        return rawText;
    }

    public void setRawText(String rawText) {
        this.rawText = rawText;
    }

    public EnquiryChannel getChannel() {
        return channel;
    }

    public void setChannel(EnquiryChannel channel) {
        this.channel = channel;
    }
}

