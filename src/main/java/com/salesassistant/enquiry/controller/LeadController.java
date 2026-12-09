
package com.salesassistant.enquiry.controller;
import com.salesassistant.enquiry.entity.LeadPriority;
import com.salesassistant.enquiry.entity.LeadIntent;
import com.salesassistant.enquiry.entity.UserRole;
import com.salesassistant.enquiry.dto.request.ApproveLeadRequest;
import com.salesassistant.enquiry.dto.response.ApproveLeadResponse;
import com.salesassistant.enquiry.dto.response.LeadResponse;
import com.salesassistant.enquiry.entity.Lead;
import com.salesassistant.enquiry.entity.ReplyDraft;
import com.salesassistant.enquiry.entity.User;
import com.salesassistant.enquiry.repository.UserRepository;
import com.salesassistant.enquiry.service.LeadService;
import com.salesassistant.enquiry.service.ReplyDraftService;

import jakarta.validation.Valid;
import com.salesassistant.enquiry.entity.UserRole;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/leads")
public class LeadController {

    private final LeadService leadService;
    private final ReplyDraftService replyDraftService;
    private final UserRepository userRepository;

    public LeadController(
            LeadService leadService,
            ReplyDraftService replyDraftService,
            UserRepository userRepository) {

        this.leadService = leadService;
        this.replyDraftService = replyDraftService;
        this.userRepository = userRepository;
    }

    @GetMapping
    public Page<LeadResponse> getAllLeads(
            @RequestParam(required = false) LeadPriority priority,
            @RequestParam(required = false) LeadIntent intent,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            Authentication authentication) {

        if (page < 0 || size < 1 || size > 100) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid pagination values"
            );
        }

        User currentUser = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED, "User not found"
                ));

        Pageable pageable = PageRequest.of(page, size);
        Page<Lead> leads;

        if (currentUser.getRole() == UserRole.MANAGER) {

            if (priority != null && intent != null) {
                leads = leadService.getLeadsByPriorityAndIntent(
                        priority, intent, pageable);
            } else if (priority != null) {
                leads = leadService.getLeadsByPriority(priority, pageable);
            } else if (intent != null) {
                leads = leadService.getLeadsByIntent(intent, pageable);
            } else {
                leads = leadService.getAllLeads(pageable);
            }

        } else {

            Long userId = currentUser.getId();

            if (priority != null && intent != null) {
                leads = leadService.getLeadsBySalespersonAndPriorityAndIntent(
                        userId, priority, intent, pageable);
            } else if (priority != null) {
                leads = leadService.getLeadsBySalespersonAndPriority(
                        userId, priority, pageable);
            } else if (intent != null) {
                leads = leadService.getLeadsBySalespersonAndIntent(
                        userId, intent, pageable);
            } else {
                leads = leadService.getLeadsBySalesperson(userId, pageable);
            }
        }

        return leads.map(LeadResponse::new);
    }
    @PostMapping("/{id}/approve")
    public ApproveLeadResponse approveLead(
            @PathVariable Long id,
            @Valid @RequestBody(required = false) ApproveLeadRequest request,
            Authentication authentication) {

        // Get the lead
        Lead lead = leadService.getLeadById(id);

        if (lead == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Lead not found");
        }

        // Check whether the current user can access this lead
        User currentUser = getCurrentUser(authentication);
        checkLeadAccess(lead, currentUser);

        // Find the draft associated with this lead
        ReplyDraft draft = replyDraftService.getDraftByLeadId(id);

        if (draft == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Reply draft not found for this lead");
        }

        // Apply edited reply if provided
        if (request != null && request.getEditedReply() != null) {

            if (request.getEditedReply().isBlank()) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Edited reply cannot be blank");
            }

            replyDraftService.editDraft(
                    draft.getId(), request.getEditedReply());
        }

        // Approve the final draft
        ReplyDraft approvedDraft = replyDraftService.approveDraft(
                draft.getId(), currentUser.getId());

        return new ApproveLeadResponse(
                id,
                approvedDraft.getId(),
                approvedDraft.getDraftMessage(),
                approvedDraft.getStatus(),
                approvedDraft.getApprovedAt(),
                null
        );
    }
    @PostMapping("/{id}/send")
    public ApproveLeadResponse sendApprovedReply(
            @PathVariable Long id,
            Authentication authentication) {

        // Get the lead
        Lead lead = leadService.getLeadById(id);

        if (lead == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Lead not found");
        }

        // Check ownership
        User currentUser = getCurrentUser(authentication);
        checkLeadAccess(lead, currentUser);

        // Find the reply draft
        ReplyDraft draft = replyDraftService.getDraftByLeadId(id);

        if (draft == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Reply draft not found for this lead");
        }

        // Send approved reply (simulated)
        ReplyDraft sentDraft =
                replyDraftService.sendApprovedDraft(draft.getId());

        return new ApproveLeadResponse(
                id,
                sentDraft.getId(),
                sentDraft.getDraftMessage(),
                sentDraft.getStatus(),
                sentDraft.getApprovedAt(),
                sentDraft.getSentAt()
        );
    }
    private User getCurrentUser(Authentication authentication) {
        return userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,
                        "User not found"
                ));
    }

    private void checkLeadAccess(Lead lead, User currentUser) {

        if (currentUser.getRole() == UserRole.MANAGER) {
            return;
        }

        if (lead.getAssignedTo() == null ||
                !lead.getAssignedTo().getId().equals(currentUser.getId())) {

            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "You are not allowed to access this lead"
            );
        }
    }
}
