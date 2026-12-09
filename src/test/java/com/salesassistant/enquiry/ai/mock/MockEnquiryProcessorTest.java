
package com.salesassistant.enquiry.ai.mock;

import com.salesassistant.enquiry.ai.EnquiryProcessingResult;
import com.salesassistant.enquiry.entity.LeadIntent;
import com.salesassistant.enquiry.entity.LeadPriority;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MockEnquiryProcessorTest {

    private MockEnquiryProcessor processor;

    @BeforeEach
    void setUp() {
        processor = new MockEnquiryProcessor();
    }

    @Test
    void shouldIdentifyNormalEnquiry() {

        EnquiryProcessingResult result =
                processor.process("I need 2 cotton sarees");

        assertEquals(LeadIntent.NEW_ENQUIRY, result.getIntent());
        assertEquals(LeadPriority.MEDIUM, result.getPriority());
        assertEquals("cotton sarees", result.getProductService());
        assertEquals(2, result.getQuantity());
    }

    @Test
    void shouldIdentifyPriceRequest() {

        EnquiryProcessingResult result =
                processor.process("Please share the price of 2 silk sarees");

        assertEquals(LeadIntent.PRICE_REQUEST, result.getIntent());
    }

    @Test
    void shouldIdentifyComplaint() {

        EnquiryProcessingResult result =
                processor.process("I received a damaged cotton saree");

        assertEquals(LeadIntent.COMPLAINT, result.getIntent());
        assertEquals(LeadPriority.HIGH, result.getPriority());
    }

    @Test
    void shouldIdentifySpam() {

        EnquiryProcessingResult result =
                processor.process("You won a lottery prize! Click this link");

        assertEquals(LeadIntent.SPAM, result.getIntent());
        assertEquals(LeadPriority.LOW, result.getPriority());
    }

    @Test
    void shouldIdentifyUrgentEnquiry() {

        EnquiryProcessingResult result =
                processor.process("I need 3 cotton sarees urgently");

        assertEquals(LeadPriority.HIGH, result.getPriority());
    }

    @Test
    void shouldExtractCustomerName() {

        EnquiryProcessingResult result =
                processor.process("My name is Priya. I need 2 silk sarees");

        assertEquals("Priya", result.getName());
    }

    @Test
    void shouldExtractPhoneNumber() {

        EnquiryProcessingResult result =
                processor.process("My phone number is 9876543210. I need sarees");

        assertEquals("9876543210", result.getPhone());
    }
}

