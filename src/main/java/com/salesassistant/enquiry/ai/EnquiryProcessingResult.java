
package com.salesassistant.enquiry.ai;

import com.salesassistant.enquiry.entity.LeadIntent;
import com.salesassistant.enquiry.entity.LeadPriority;

import java.math.BigDecimal;
import java.time.LocalDate;

public class EnquiryProcessingResult {

    private String name;
    private String phone;
    private String productService;
    private Integer quantity;
    private BigDecimal budget;
    private LocalDate requiredDate;
    private LeadIntent intent;
    private LeadPriority priority;
    private String priorityReason;
    private LocalDate followUpDueDate;
    private String draftReply;

    public EnquiryProcessingResult() {
    }

    // Getters and setters

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getProductService() {
        return productService;
    }

    public void setProductService(String productService) {
        this.productService = productService;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getBudget() {
        return budget;
    }

    public void setBudget(BigDecimal budget) {
        this.budget = budget;
    }

    public LocalDate getRequiredDate() {
        return requiredDate;
    }

    public void setRequiredDate(LocalDate requiredDate) {
        this.requiredDate = requiredDate;
    }

    public LeadIntent getIntent() {
        return intent;
    }

    public void setIntent(LeadIntent intent) {
        this.intent = intent;
    }

    public LeadPriority getPriority() {
        return priority;
    }

    public void setPriority(LeadPriority priority) {
        this.priority = priority;
    }

    public String getPriorityReason() {
        return priorityReason;
    }

    public void setPriorityReason(String priorityReason) {
        this.priorityReason = priorityReason;
    }

    public LocalDate getFollowUpDueDate() {
        return followUpDueDate;
    }

    public void setFollowUpDueDate(LocalDate followUpDueDate) {
        this.followUpDueDate = followUpDueDate;
    }

    public String getDraftReply() {
        return draftReply;
    }

    public void setDraftReply(String draftReply) {
        this.draftReply = draftReply;
    }
}

