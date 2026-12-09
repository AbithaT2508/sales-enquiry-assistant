package com.salesassistant.enquiry.repository;

import com.salesassistant.enquiry.entity.Lead;
import com.salesassistant.enquiry.entity.LeadIntent;
import com.salesassistant.enquiry.entity.LeadPriority;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;

@Repository
public interface LeadRepository extends JpaRepository<Lead, Long> {

    List<Lead> findByPriority(LeadPriority priority);

    List<Lead> findByIntent(LeadIntent intent);

    List<Lead> findByAssignedToId(Long userId);

    Optional<Lead> findByEnquiryId(Long enquiryId);

    // Combined filtering
    List<Lead> findByPriorityAndIntent(
            LeadPriority priority,
            LeadIntent intent
    );
    // Pagination
    Page<Lead> findAll(Pageable pageable);

    Page<Lead> findByPriority(LeadPriority priority, Pageable pageable);

    Page<Lead> findByIntent(LeadIntent intent, Pageable pageable);

    Page<Lead> findByPriorityAndIntent(
            LeadPriority priority,
            LeadIntent intent,
            Pageable pageable
    );
    // Pagination and filtering for assigned salesperson
    Page<Lead> findByAssignedToId(Long userId, Pageable pageable);

    Page<Lead> findByAssignedToIdAndPriority(
            Long userId,
            LeadPriority priority,
            Pageable pageable
    );

    Page<Lead> findByAssignedToIdAndIntent(
            Long userId,
            LeadIntent intent,
            Pageable pageable
    );

    Page<Lead> findByAssignedToIdAndPriorityAndIntent(
            Long userId,
            LeadPriority priority,
            LeadIntent intent,
            Pageable pageable
    );
}