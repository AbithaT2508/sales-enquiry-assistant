package com.salesassistant.enquiry.service;

import com.salesassistant.enquiry.repository.FollowUpTaskRepository;
import org.springframework.stereotype.Service;
import com.salesassistant.enquiry.entity.FollowUpTask;
import com.salesassistant.enquiry.entity.Lead;
import java.time.LocalDateTime;
import com.salesassistant.enquiry.entity.FollowUpStatus;
import java.util.List;
@Service
public class FollowUpTaskService {

    private final FollowUpTaskRepository followUpTaskRepository;

    public FollowUpTaskService(FollowUpTaskRepository followUpTaskRepository) {
        this.followUpTaskRepository = followUpTaskRepository;
    }

    public FollowUpTask createFollowUpTask(
            Lead lead,
            LocalDateTime dueDate) {

        FollowUpTask task = new FollowUpTask();

        task.setLead(lead);
        task.setDueDate(dueDate);

        return followUpTaskRepository.save(task);
    }
    public List<FollowUpTask> getPendingTasks() {

        return followUpTaskRepository.findByStatus(
                FollowUpStatus.PENDING
        );
    }

    public List<FollowUpTask> getOverdueTasks() {

        return followUpTaskRepository.findByStatusAndDueDateBefore(
                FollowUpStatus.PENDING,
                LocalDateTime.now()
        );
    }

}
