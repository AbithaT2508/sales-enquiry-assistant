
# AI Sales Enquiry Follow-up Assistant
## Evaluation Report

### 1. Objective
To evaluate the extraction accuracy of the MockEnquiryProcessor using 20 synthetic customer enquiries.

### 2. Test Details

- Total synthetic enquiries: 20
- Total field checks: 85
- Evaluation approach: Expected values compared with actual extracted values.
- Processor tested: MockEnquiryProcessor

### 3. Evaluation Results

| Metric | Result |
|---|---:|
| Total field checks | 85 |
| Passed checks | 85 |
| Failed checks | 0 |
| Accuracy | 100.00% |

### 4. Fields Evaluated

- Customer name
- Phone number
- Product or service
- Quantity
- Budget
- Enquiry intent
- Priority

### 5. Test Coverage

The evaluation dataset contains 20 synthetic enquiries covering normal enquiries, price requests, complaints, spam, prompt injection, follow-ups, multilingual enquiries, urgent enquiries, and missing information.

### 6. Conclusion

The MockEnquiryProcessor achieved 100.00% extraction accuracy across 85 expected field checks from 20 synthetic enquiries.

All 85 field checks passed, with zero failures.

Note: This result applies to the current mock processor and synthetic evaluation dataset. It does not represent the accuracy of the Ollama model.
