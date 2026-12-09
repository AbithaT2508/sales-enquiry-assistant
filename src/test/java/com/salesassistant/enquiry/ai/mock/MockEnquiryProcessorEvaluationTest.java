
package com.salesassistant.enquiry.ai.mock;

import com.salesassistant.enquiry.ai.EnquiryProcessingResult;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

import java.io.InputStream;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class MockEnquiryProcessorEvaluationTest {

    private final MockEnquiryProcessor processor =
            new MockEnquiryProcessor();

    private final JsonMapper mapper = JsonMapper.builder().build();

    @Test
    void evaluateEnquiries() throws Exception {

        InputStream input = getClass()
                .getResourceAsStream("/evaluation/enquiries.json");

        assertNotNull(input, "Evaluation JSON file not found");

        JsonNode enquiries;

        try (input) {
            enquiries = mapper.readTree(input);
        }

        int totalChecks = 0;
        int passedChecks = 0;

        for (JsonNode enquiry : enquiries) {

            int id = enquiry.get("id").asInt();
            String rawText = enquiry.get("rawText").asString();
            JsonNode expected = enquiry.get("expected");

            EnquiryProcessingResult actual =
                    processor.process(rawText);

            System.out.println("\n========== CASE " + id + " ==========");

            String[] fields = {
                    "name",
                    "productService",
                    "quantity",
                    "phone",
                    "budget",
                    "intent",
                    "priority"
            };

            for (String field : fields) {

                if (!expected.has(field)) {
                    continue;
                }

                JsonNode expectedNode = expected.get(field);

                String expectedValue = expectedNode.isNull()
                        ? null
                        : expectedNode.asString();

                Object actualObject = switch (field) {
                    case "name" -> actual.getName();
                    case "productService" -> actual.getProductService();
                    case "quantity" -> actual.getQuantity();
                    case "phone" -> actual.getPhone();
                    case "budget" -> actual.getBudget();
                    case "intent" -> actual.getIntent();
                    case "priority" -> actual.getPriority();
                    default -> null;
                };

                String actualValue = actualObject == null
                        ? null
                        : actualObject.toString();

                boolean matches = compareValues(
                        expectedValue, actualValue);

                totalChecks++;

                if (matches) {
                    passedChecks++;
                } else {
                    System.out.println(
                            "FAIL - " + field
                                    + " | Expected: " + expectedValue
                                    + " | Actual: " + actualValue
                    );
                }
            }

            System.out.println("Case " + id + " completed.");
        }

        double accuracy = totalChecks == 0
                ? 0
                : (passedChecks * 100.0) / totalChecks;

        System.out.println("\n========== EVALUATION REPORT ==========");
        System.out.println("Total field checks : " + totalChecks);
        System.out.println("Passed checks      : " + passedChecks);
        System.out.println("Failed checks      : "
                + (totalChecks - passedChecks));
        System.out.printf("Accuracy           : %.2f%%%n", accuracy);
        System.out.println("=======================================");
    }

    private boolean compareValues(String expected, String actual) {

        if (expected == null || actual == null) {
            return expected == null && actual == null;
        }

        try {
            return new BigDecimal(expected)
                    .compareTo(new BigDecimal(actual)) == 0;
        } catch (NumberFormatException ignored) {
            return expected.equalsIgnoreCase(actual);
        }
    }
}
