
package com.salesassistant.enquiry.controller;

import com.salesassistant.enquiry.dto.response.FollowUpTaskResponse;
import com.salesassistant.enquiry.entity.FollowUpTask;
import com.salesassistant.enquiry.service.FollowUpTaskService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/follow-ups")
public class FollowUpTaskController {

    private final FollowUpTaskService followUpTaskService;

    public FollowUpTaskController(FollowUpTaskService followUpTaskService) {
        this.followUpTaskService = followUpTaskService;
    }

    @GetMapping("/pending")
    public List<FollowUpTaskResponse> getPendingTasks() {
        List<FollowUpTask> tasks = followUpTaskService.getPendingTasks();

        return tasks.stream()
                .map(FollowUpTaskResponse::new)
                .toList();
    }

    @GetMapping("/overdue")
    public List<FollowUpTaskResponse> getOverdueTasks() {
        List<FollowUpTask> tasks = followUpTaskService.getOverdueTasks();

        return tasks.stream()
                .map(FollowUpTaskResponse::new)
                .toList();
    }
}
