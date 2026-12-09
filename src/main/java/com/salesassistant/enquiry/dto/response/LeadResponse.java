package com.salesassistant.enquiry.dto.response;

import com.salesassistant.enquiry.entity.Lead;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class LeadResponse {

    private Long id;
    private Long enquiryId;
    private String productService;
    private Integer quantity;
    private BigDecimal budget;
    private LocalDate requiredDate;
    private String intent;
    private String priority;
    private String priorityReason;
    private LocalDateTime createdAt;

    public LeadResponse(Lead lead) {
        this.id = lead.getId();
        this.enquiryId = lead.getEnquiry().getId();
        this.productService = lead.getProductService();
        this.quantity = lead.getQuantity();
        this.budget = lead.getBudget();
        this.requiredDate = lead.getRequiredDate();
        this.intent = lead.getIntent().name();
        this.priority = lead.getPriority().name();
        this.priorityReason = lead.getPriorityReason();
        this.createdAt = lead.getCreatedAt();
    }

    public Long getId() {
        return id;
    }

    public Long getEnquiryId() {
        return enquiryId;
    }

    public String getProductService() {
        return productService;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public BigDecimal getBudget() {
        return budget;
    }

    public LocalDate getRequiredDate() {
        return requiredDate;
    }

    public String getIntent() {
        return intent;
    }

    public String getPriority() {
        return priority;
    }

    public String getPriorityReason() {
        return priorityReason;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
