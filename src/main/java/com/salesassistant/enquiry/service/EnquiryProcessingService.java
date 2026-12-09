package com.salesassistant.enquiry.service;

import com.salesassistant.enquiry.ai.EnquiryProcessingResult;
import com.salesassistant.enquiry.ai.mock.MockEnquiryProcessor;
import com.salesassistant.enquiry.entity.*;
import org.springframework.stereotype.Service;
import com.salesassistant.enquiry.service.LeadService;
import com.salesassistant.enquiry.service.FollowUpTaskService;
import com.salesassistant.enquiry.service.ReplyDraftService;
import com.salesassistant.enquiry.ai.ollama.OllamaEnquiryProcessor;
import java.time.LocalDateTime;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import com.salesassistant.enquiry.entity.Product;
import java.util.List;
import java.time.LocalDate;
import com.salesassistant.enquiry.service.ProductService;
import com.salesassistant.enquiry.entity.User;
@Service
public class EnquiryProcessingService {

    private final OllamaEnquiryProcessor ollamaEnquiryProcessor;
    private final EnquiryService enquiryService;
    private final LeadService leadService;
    private final FollowUpTaskService followUpTaskService;
    private final ReplyDraftService replyDraftService;
    private final ProductService productService;
    public EnquiryProcessingService(
            OllamaEnquiryProcessor ollamaEnquiryProcessor, EnquiryService enquiryService,
            LeadService leadService,FollowUpTaskService followUpTaskService,
            ReplyDraftService replyDraftService,ProductService productService) {
        this.ollamaEnquiryProcessor = ollamaEnquiryProcessor;
        this.enquiryService = enquiryService;
        this.leadService = leadService;
        this.followUpTaskService = followUpTaskService;
        this.replyDraftService = replyDraftService;
        this.productService = productService;
    }

    private String generatePriceReply(EnquiryProcessingResult result) {

        String searchTerm = result.getProductService();

        if (searchTerm == null || searchTerm.isBlank()) {
            return "Thank you for your enquiry. Please tell us which product you are interested in so we can share its price.";
        }

        searchTerm = searchTerm.toLowerCase().trim();

        // Normalize common plural product names.
        if (searchTerm.equals("sarees")) {
            searchTerm = "saree";
        } else if (searchTerm.equals("shirts")) {
            searchTerm = "shirt";
        } else if (searchTerm.equals("shoes")) {
            searchTerm = "shoe";
        }

        List<Product> products = productService.getActiveProducts();

        StringBuilder reply = new StringBuilder();
        reply.append("Here are the prices from our product list:\n");

        boolean found = false;

        for (Product product : products) {

            String productName = product.getName().toLowerCase();

            // Match the requested product and its descriptive words.
            boolean matches = true;

            String[] searchWords = searchTerm
                    .replace("sarees", "saree")
                    .replace("shirts", "shirt")
                    .replace("shoes", "shoe")
                    .split("\\s+");

            for (String word : searchWords) {
                if (!productName.contains(word)) {
                    matches = false;
                    break;
                }
            }

            if (matches) {
                reply.append(product.getName())
                        .append(" - Rs. ")
                        .append(product.getPrice())
                        .append("\n");

                found = true;
            }
        }

        if (!found) {
            return "Thank you for your enquiry. We don't currently have a matching product price in our product list. Our team will confirm it with you.";
        }

        return reply.toString();
    }
    public EnquiryProcessingResult processEnquiry(
            Enquiry enquiry,
            User assignedUser) {
                    // Step 0: Prevent duplicate Lead creation
            if (leadService.findLeadByEnquiryId(enquiry.getId()) != null) {
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "This enquiry has already been processed"
                );
            }

            // Mark enquiry as PROCESSING
            enquiry.setStatus(EnquiryStatus.PROCESSING);
            enquiryService.saveEnquiry(enquiry);
        try{
        // Step 1: Process the enquiry
        EnquiryProcessingResult result =
                ollamaEnquiryProcessor.process(enquiry.getRawText());
            if (result.getIntent() == LeadIntent.PRICE_REQUEST) {
                result.setDraftReply(generatePriceReply(result));
            }
        // Find existing customer or create a new customer
        Customer customer = enquiryService.findOrCreateCustomer(
                result.getPhone(),
                result.getName()
        );
        // Link customer to enquiry
        enquiry.setCustomer(customer);
        enquiryService.saveEnquiry(enquiry);

        // Step 2: Create a Lead
        Lead lead = new Lead();

        lead.setEnquiry(enquiry);
        lead.setCustomer(enquiry.getCustomer());
            lead.setAssignedTo(assignedUser);
        lead.setProductService(result.getProductService());
        lead.setQuantity(result.getQuantity());
        lead.setBudget(result.getBudget());
        lead.setRequiredDate(result.getRequiredDate());
        lead.setIntent(result.getIntent());
        lead.setPriority(result.getPriority());
        lead.setPriorityReason(result.getPriorityReason());

        // Step 3: Save the Lead
        Lead savedLead = leadService.saveLead(lead);

        // Step 4: Create Follow-up Task and Reply Draft only for non-spam enquiries
        if (result.getIntent() != LeadIntent.SPAM) {

            LocalDate followUpLocalDate = result.getRequiredDate();

            if (followUpLocalDate == null) {
                followUpLocalDate = LocalDate.now().plusDays(1);
            }

            LocalDateTime followUpDate = followUpLocalDate.atTime(10, 0);

            result.setFollowUpDueDate(followUpLocalDate);

            followUpTaskService.createFollowUpTask(savedLead, followUpDate);

            // Create Reply Draft
            ReplyDraft replyDraft = new ReplyDraft(
                    savedLead,
                    result.getDraftReply()
            );

            replyDraftService.saveDraft(replyDraft);

        } else {
            result.setFollowUpDueDate(null);
            result.setDraftReply(null);
        }

            // Mark enquiry as successfully processed
            enquiry.setStatus(EnquiryStatus.PROCESSED);
            enquiryService.saveEnquiry(enquiry);

            return result;

        } catch (Exception e) {

            // Mark enquiry as failed
            enquiry.setStatus(EnquiryStatus.FAILED);
            enquiryService.saveEnquiry(enquiry);

            throw e;
        }
    }


}

