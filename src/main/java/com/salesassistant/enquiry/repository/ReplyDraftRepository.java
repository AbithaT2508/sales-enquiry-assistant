package com.salesassistant.enquiry.repository;

import com.salesassistant.enquiry.entity.ReplyDraft;
import com.salesassistant.enquiry.entity.ReplyDraftStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ReplyDraftRepository
        extends JpaRepository<ReplyDraft, Long> {

    Optional<ReplyDraft> findByLeadId(Long leadId);

    // Find reply drafts waiting for approval
    java.util.List<ReplyDraft> findByStatus(ReplyDraftStatus status);

}
