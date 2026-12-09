# AI Sales Enquiry Follow-up Assistant

## 1. Project Overview

The AI Sales Enquiry Follow-up Assistant is a backend application that helps sales teams manage customer enquiries, identify potential leads, prioritize enquiries, and manage follow-up activities.

The application uses AI to extract useful information from customer messages and generate suggested replies. Salespeople can review and approve replies before sending them. Message sending is simulated.

## 2. Technologies Used

- Java 21
- Spring Boot 4
- Spring Security
- Spring Data JPA
- PostgreSQL 18
- JWT Authentication
- BCrypt Password Encoding
- Ollama (Local LLM)
- Llama 3.2 1B model
- Maven
- JUnit 5
- Postman

## 3. Main Features

### Enquiry Management
- Receive customer enquiries through REST APIs.
- Store raw enquiry messages and communication channels.
- Process enquiries using AI.

### AI Enquiry Processing
- Extract customer name and phone number.
- Identify requested product or service.
- Extract quantity, budget, and required date.
- Classify enquiry intent.
- Assign lead priority with a reason.
- Generate suggested customer replies.
- Support English, Tamil, and Hindi messages.
- Provide mock AI processing when required.

### Lead Management
- View leads with pagination.
- Filter leads by priority and intent.
- Restrict salesperson access to assigned leads.
- Allow managers to view all leads.

### Follow-up Management
- Create follow-up tasks.
- View pending follow-ups.
- View overdue follow-ups.

### Reply Approval
- Allow salespeople to review and edit draft replies.
- Approve replies before sending.
- Simulate message sending.

### Product Management
- Upload product information using CSV.
- Use product list prices when generating price replies.
- Restrict product uploads to managers.

### Authentication and Authorization
- User registration and login.
- JWT-based authentication.
- BCrypt password hashing.
- SALESPERSON and MANAGER roles.

## 4. AI Safety Measures

- Mask phone numbers and email addresses before sending messages to the LLM.
- Validate AI-generated output.
- Handle invalid AI responses and processing failures.
- Use mock processing as a fallback.
- Protect against prompt injection.
- Avoid inventing product prices, discounts, stock availability, or delivery promises.

## 5. Project Setup

### Prerequisites

Install the following:

- Java 21
- PostgreSQL 18
- IntelliJ IDEA
- Ollama (optional when using mock mode)

### Database Setup

Create a PostgreSQL database:

```sql
CREATE DATABASE sales_enquiry_db;
```

Configure your database connection and credentials in the application's environment variables or configuration.

Do not commit passwords, JWT secrets, or other sensitive credentials.

### Run the Application

On Windows, open the project terminal and execute:

```bash
.\mvnw.cmd spring-boot:run
```

The application starts using the configured Spring Boot port.

## 6. API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | /auth/register | Register salesperson |
| POST | /auth/login | Login and receive JWT |
| POST | /enquiries | Create enquiry |
| POST | /enquiries/{id}/process | Process enquiry |
| GET | /leads | View and filter leads |
| POST | /leads/{id}/approve | Approve or edit reply |
| POST | /leads/{id}/send | Simulate sending reply |
| GET | /follow-ups/pending | View pending follow-ups |
| GET | /follow-ups/overdue | View overdue follow-ups |
| POST | /products/upload | Upload product CSV (Manager only) |

Protected endpoints require a valid JWT Bearer token.

## 7. AI Processing Modes

The application supports:

- **Ollama mode:** Uses a locally running LLM for enquiry processing.
- **Mock mode:** Uses deterministic Java-based processing without requiring an external AI service.

Mock mode is useful for testing and evaluation.

## 8. Testing and Evaluation

The project includes:
- JUnit unit tests for MockEnquiryProcessor.
- A synthetic evaluation dataset containing 20 enquiries.
- Evaluation of extracted fields and classification results.

### Mock Processor Evaluation Results

- Total synthetic enquiries: 20
- Total field checks: 85
- Passed checks: 85
- Failed checks: 0
- Mock processor accuracy: 100%

Note: This result measures the deterministic mock processor against the prepared expected values. It does not represent Ollama model accuracy.

## 9. Security and Access Control

- JWT-based stateless authentication.
- Passwords stored using BCrypt.
- Salespeople can access only their assigned leads.
- Managers can view all leads.
- Only managers can upload product lists.

## 10. Important Note

This is a backend assessment project using synthetic customer data. Reply sending is simulated; no actual WhatsApp, SMS, or email messages are sent.