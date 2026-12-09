
package com.salesassistant.enquiry.dto.request;

import jakarta.validation.constraints.Size;

public class ApproveLeadRequest {

    @Size(max = 5000, message = "Reply cannot exceed 5000 characters")
    private String editedReply;

    public String getEditedReply() {
        return editedReply;
    }

    public void setEditedReply(String editedReply) {
        this.editedReply = editedReply;
    }
}
