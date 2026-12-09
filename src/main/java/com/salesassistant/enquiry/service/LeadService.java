package com.salesassistant.enquiry.service;

import com.salesassistant.enquiry.repository.LeadRepository;
import org.springframework.stereotype.Service;
import com.salesassistant.enquiry.entity.Lead;
import java.util.List;
import com.salesassistant.enquiry.entity.LeadPriority;
import com.salesassistant.enquiry.entity.LeadIntent;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
@Service
public class LeadService {

    private final LeadRepository leadRepository;

    public LeadService(LeadRepository leadRepository) {
        this.leadRepository = leadRepository;
    }
    public Lead saveLead(Lead lead) {
        return leadRepository.save(lead);
    }
    public Lead getLeadById(Long leadId) {

        return leadRepository.findById(leadId)
                .orElse(null);
    }
    public Lead findLeadByEnquiryId(Long enquiryId) {
        return leadRepository.findByEnquiryId(enquiryId).orElse(null);
    }
    public List<Lead> getAllLeads() {
        return leadRepository.findAll();
    }
    public List<Lead> getLeadsByPriority(LeadPriority priority) {
        return leadRepository.findByPriority(priority);
    }

    public List<Lead> getLeadsByIntent(LeadIntent intent) {
        return leadRepository.findByIntent(intent);
    }
    public List<Lead> getLeadsByPriorityAndIntent(
            LeadPriority priority,
            LeadIntent intent) {

        return leadRepository.findByPriorityAndIntent(priority, intent);
    }
    // Get all Leads with pagination
    public Page<Lead> getAllLeads(Pageable pageable) {
        return leadRepository.findAll(pageable);
    }

    // Filter by priority with pagination
    public Page<Lead> getLeadsByPriority(
            LeadPriority priority, Pageable pageable) {
        return leadRepository.findByPriority(priority, pageable);
    }

    // Filter by intent with pagination
    public Page<Lead> getLeadsByIntent(
            LeadIntent intent, Pageable pageable) {
        return leadRepository.findByIntent(intent, pageable);
    }

    // Filter by priority and intent with pagination
    public Page<Lead> getLeadsByPriorityAndIntent(
            LeadPriority priority,
            LeadIntent intent,
            Pageable pageable) {

        return leadRepository.findByPriorityAndIntent(
                priority, intent, pageable);
    }
    // Get assigned leads with pagination
    public Page<Lead> getLeadsBySalesperson(
            Long userId, Pageable pageable) {
        return leadRepository.findByAssignedToId(userId, pageable);
    }

    // Filter assigned leads by priority
    public Page<Lead> getLeadsBySalespersonAndPriority(
            Long userId, LeadPriority priority, Pageable pageable) {
        return leadRepository.findByAssignedToIdAndPriority(
                userId, priority, pageable);
    }

    // Filter assigned leads by intent
    public Page<Lead> getLeadsBySalespersonAndIntent(
            Long userId, LeadIntent intent, Pageable pageable) {
        return leadRepository.findByAssignedToIdAndIntent(
                userId, intent, pageable);
    }

    // Filter assigned leads by priority and intent
    public Page<Lead> getLeadsBySalespersonAndPriorityAndIntent(
            Long userId, LeadPriority priority,
            LeadIntent intent, Pageable pageable) {
        return leadRepository.findByAssignedToIdAndPriorityAndIntent(
                userId, priority, intent, pageable);
    }

    public List<Lead> getLeadsBySalesperson(Long userId) {
        return leadRepository.findByAssignedToId(userId);
    }

}
