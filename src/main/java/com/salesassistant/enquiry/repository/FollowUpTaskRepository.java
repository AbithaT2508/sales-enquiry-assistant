
package com.salesassistant.enquiry.repository;

import com.salesassistant.enquiry.entity.FollowUpTask;
import com.salesassistant.enquiry.entity.FollowUpStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface FollowUpTaskRepository
        extends JpaRepository<FollowUpTask, Long> {

    List<FollowUpTask> findByStatus(FollowUpStatus status);

    List<FollowUpTask> findByAssignedToId(Long userId);

    List<FollowUpTask> findByStatusAndDueDateBefore(
            FollowUpStatus status,
            LocalDateTime currentDateTime
    );
}

