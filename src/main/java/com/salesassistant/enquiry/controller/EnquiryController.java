
package com.salesassistant.enquiry.controller;

import com.salesassistant.enquiry.dto.request.EnquiryRequest;
import com.salesassistant.enquiry.dto.response.EnquiryResponse;
import com.salesassistant.enquiry.entity.Enquiry;
import com.salesassistant.enquiry.service.EnquiryService;
import com.salesassistant.enquiry.ai.EnquiryProcessingResult;
import com.salesassistant.enquiry.service.EnquiryProcessingService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.salesassistant.enquiry.service.AuthenticationService;
import com.salesassistant.enquiry.entity.User;
import org.springframework.security.core.Authentication;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
@RestController
@RequestMapping("/enquiries")
public class EnquiryController {

    private final EnquiryService enquiryService;
    private final EnquiryProcessingService enquiryProcessingService;
    private final AuthenticationService authenticationService;
    public EnquiryController(EnquiryService enquiryService, EnquiryProcessingService enquiryProcessingService,AuthenticationService authenticationService) {
        this.enquiryService = enquiryService;
        this.enquiryProcessingService = enquiryProcessingService;
        this.authenticationService = authenticationService;

    }

    @PostMapping
    public ResponseEntity<EnquiryResponse> createEnquiry(
            @Valid @RequestBody EnquiryRequest request) {

        Enquiry enquiry = enquiryService.createEnquiry(
                request.getRawText(),
                request.getChannel()
        );

        EnquiryResponse response = new EnquiryResponse(
                enquiry.getId(),
                enquiry.getRawText(),
                enquiry.getChannel(),
                enquiry.getStatus(),
                enquiry.getCreatedAt()
        );

        return ResponseEntity.ok(response);
    }

    @PostMapping("/{id}/process")
    public ResponseEntity<EnquiryProcessingResult> processEnquiry(
            @PathVariable Long id,
            Authentication authentication) {

        Enquiry enquiry = enquiryService.getEnquiryById(id);

        User assignedUser = authenticationService.findUserByEmail(
                authentication.getName()
        );

        if (assignedUser == null || !assignedUser.isActive()) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Authenticated user not found"
            );
        }

        EnquiryProcessingResult result =
                enquiryProcessingService.processEnquiry(
                        enquiry,
                        assignedUser
                );

        return ResponseEntity.ok(result);
    }

}
