
package com.salesassistant.enquiry.service;

import com.salesassistant.enquiry.entity.ReplyDraft;
import com.salesassistant.enquiry.entity.ReplyDraftStatus;
import com.salesassistant.enquiry.entity.User;
import com.salesassistant.enquiry.repository.ReplyDraftRepository;
import com.salesassistant.enquiry.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReplyDraftService {

    private final ReplyDraftRepository replyDraftRepository;
    private final UserRepository userRepository;

    public ReplyDraftService(
            ReplyDraftRepository replyDraftRepository,
            UserRepository userRepository) {
        this.replyDraftRepository = replyDraftRepository;
        this.userRepository = userRepository;
    }

    public ReplyDraft saveDraft(ReplyDraft draft) {
        return replyDraftRepository.save(draft);
    }

    public ReplyDraft getDraftByLeadId(Long leadId) {
        return replyDraftRepository.findByLeadId(leadId).orElse(null);
    }

    public List<ReplyDraft> getPendingDrafts() {
        return replyDraftRepository.findByStatus(ReplyDraftStatus.PENDING);
    }

    public ReplyDraft approveDraft(Long draftId, Long approvedById) {

        ReplyDraft draft = replyDraftRepository.findById(draftId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Draft not found"));

        if (draft.getStatus() == ReplyDraftStatus.APPROVED) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Draft is already approved");
        }

        User salesperson = userRepository.findById(approvedById)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Salesperson not found"));

        draft.setApprovedBy(salesperson);
        draft.setStatus(ReplyDraftStatus.APPROVED);
        draft.setApprovedAt(LocalDateTime.now());

        return replyDraftRepository.save(draft);
    }

    public ReplyDraft editDraft(Long draftId, String updatedMessage) {

        ReplyDraft draft = replyDraftRepository.findById(draftId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Draft not found"));

        draft.setDraftMessage(updatedMessage);
        draft.setStatus(ReplyDraftStatus.EDITED);

        return replyDraftRepository.save(draft);
    }
    public ReplyDraft sendApprovedDraft(Long draftId) {

        ReplyDraft draft = replyDraftRepository.findById(draftId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Draft not found"));

        if (draft.getStatus() != ReplyDraftStatus.APPROVED) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Only approved drafts can be sent");
        }

        draft.setStatus(ReplyDraftStatus.SENT);
        draft.setSentAt(LocalDateTime.now());

        return replyDraftRepository.save(draft);
    }
}
