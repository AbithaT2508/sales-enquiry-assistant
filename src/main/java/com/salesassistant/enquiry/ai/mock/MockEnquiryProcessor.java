
package com.salesassistant.enquiry.ai.mock;

import com.salesassistant.enquiry.ai.EnquiryProcessingResult;
import com.salesassistant.enquiry.entity.LeadIntent;
import com.salesassistant.enquiry.entity.LeadPriority;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.time.LocalDate;
import java.time.DayOfWeek;
import java.time.temporal.TemporalAdjusters;
@Component
public class MockEnquiryProcessor {

    public EnquiryProcessingResult process(String rawText) {
        EnquiryProcessingResult result = new EnquiryProcessingResult();

        String text = rawText.toLowerCase();
        // Extract required date
        LocalDate requiredDate = null;

      // Check numeric date: dd-MM-yyyy
        Pattern datePattern = Pattern.compile(
                "\\b(\\d{2}-\\d{2}-\\d{4})\\b"
        );

        Matcher dateMatcher = datePattern.matcher(rawText);

        if (dateMatcher.find()) {
            requiredDate = LocalDate.parse(
                    dateMatcher.group(1),
                    java.time.format.DateTimeFormatter.ofPattern("dd-MM-yyyy")
            );
        }

        // Check tomorrow / naalaikku / Tamil tomorrow
        else if (text.contains("tomorrow")
                || text.contains("naalaikku")
                || rawText.contains("நாளைக்கு")
                || rawText.contains("நாளை")) {

            requiredDate = LocalDate.now().plusDays(1);
        }

       // Check next Monday
        else if (text.contains("next monday")) {
            requiredDate = LocalDate.now()
                    .with(TemporalAdjusters.next(DayOfWeek.MONDAY));
        }

        result.setRequiredDate(requiredDate);
        // Extract budget
        Pattern budgetPattern = Pattern.compile(
                "(?i)(?:budget\\s*(?:is|of)?\\s*|under\\s*|below\\s*|around\\s*|rs\\.?\\s*|₹\\s*)(\\d+(?:,\\d+)*(?:\\.\\d+)?)"
        );

        Matcher budgetMatcher = budgetPattern.matcher(rawText);

        if (budgetMatcher.find()) {
            String budgetValue = budgetMatcher.group(1).replace(",", "");
            result.setBudget(new BigDecimal(budgetValue));
        }
        // Extract customer name
        Pattern namePattern = Pattern.compile(
                "(?i)(?:my name is|i am|i'm)\\s+([A-Za-z]+)"
        );

        Matcher nameMatcher = namePattern.matcher(rawText);

        if (nameMatcher.find()) {
            String extractedName = nameMatcher.group(1);

            if (!extractedName.equalsIgnoreCase("following")
                    && !extractedName.equalsIgnoreCase("looking")
                    && !extractedName.equalsIgnoreCase("interested")
                    && !extractedName.equalsIgnoreCase("enquiring")
                    && !extractedName.equalsIgnoreCase("checking")
                    && !extractedName.equalsIgnoreCase("just")
                    && !extractedName.equalsIgnoreCase("only")
                    && !extractedName.equalsIgnoreCase("browsing")) {

                result.setName(extractedName);
            }
        }
        // Extract phone number
        Pattern phonePattern = Pattern.compile("\\b[6-9]\\d{9}\\b");
        Matcher phoneMatcher = phonePattern.matcher(rawText);

        if (phoneMatcher.find()) {
            result.setPhone(phoneMatcher.group());
        }

        // Remove phone number before extracting quantity
        String textWithoutPhone = phoneMatcher.replaceAll(" ");

        // Extract quantity
        Pattern quantityPattern = Pattern.compile("\\b(\\d+)\\b");
        Matcher quantityMatcher = quantityPattern.matcher(textWithoutPhone);

        if (quantityMatcher.find()) {
            result.setQuantity(Integer.parseInt(quantityMatcher.group(1)));
        }


// Extract product name (English, Tamil and Hindi)

// Saree detection
        if (text.contains("saree")
                || rawText.contains("சேலை")
                || rawText.contains("புடவை")
                || rawText.contains("साड़ी")) {

            if (text.contains("silk")) {
                result.setProductService("silk sarees");
            } else if (text.contains("cotton")) {
                result.setProductService("cotton sarees");
            } else {
                result.setProductService("sarees");
            }

// Shirt detection
        } else if (text.contains("shirt")
                || rawText.contains("சட்டை")
                || rawText.contains("कमीज़")
                || rawText.contains("कमीज")) {

            if (text.contains("cotton")) {
                result.setProductService("cotton shirts");
            } else {
                result.setProductService("shirts");
            }

// Shoes detection
        } else if (text.contains("shoes")
                || rawText.contains("காலணி")
                || rawText.contains("செருப்பு")
                || rawText.contains("जूते")) {

            result.setProductService("shoes");

// Bag detection
        } else if (text.contains("bag")
                || rawText.contains("பை")
                || rawText.contains("बैग")) {

            result.setProductService("bags");
        }


        // Identify intent (English, Tamil and Hindi)

        // SPAM detection (English, Tamil and Hindi)
        if (text.contains("spam")
                || text.contains("advertisement")
                || text.contains("click this link")
                || text.contains("won a prize")
                || text.contains("lottery")
                || text.contains("free money")
                || rawText.contains("ஸ்பேம்")
                || rawText.contains("விளம்பர")
                || rawText.contains("பரிசு வென்ற")
                || rawText.contains("இணைப்பை கிளிக்")
                || rawText.contains("கிளிக் செய்யவும்")
                || rawText.contains("स्पैम")
                || rawText.contains("विज्ञापन")
                || rawText.contains("इनाम जीता")
                || rawText.contains("लॉटरी")
                || rawText.contains("मुफ्त पैसा")) {

            result.setIntent(LeadIntent.SPAM);

        // COMPLAINT detection
        } else if (text.contains("complaint")
                || text.contains("damaged")
                || text.contains("broken")
                || text.contains("defective")
                || text.contains("wrong product")
                || text.contains("not working")
                || rawText.contains("புகார்")
                || rawText.contains("சேதமடைந்த")
                || rawText.contains("பழுதான")
                || rawText.contains("शिकायत")
                || rawText.contains("खराब")
                || rawText.contains("टूटा")) {

            result.setIntent(LeadIntent.COMPLAINT);

        // FOLLOW_UP detection
        } else if (text.contains("follow up")
                || text.contains("following up")
                || text.contains("any update")
                || text.contains("status of my order")
                || text.contains("update on my order")
                || rawText.contains("புதுப்பிப்பு")
                || rawText.contains("என்ன நிலை")
                || rawText.contains("अपडेट")
                || rawText.contains("क्या स्थिति")) {

            result.setIntent(LeadIntent.FOLLOW_UP);

        // PRICE_REQUEST detection
        } else if (text.contains("price")
                || text.contains("cost")
                || text.contains("rate")
                || text.contains("quotation")
                || text.contains("how much")
                || rawText.contains("விலை")
                || rawText.contains("எவ்வளவு")
                || rawText.contains("कीमत")
                || rawText.contains("दाम")
                || rawText.contains("कितना")) {

            result.setIntent(LeadIntent.PRICE_REQUEST);

        // Default intent
        } else {

            result.setIntent(LeadIntent.NEW_ENQUIRY);
        }

        // Identify lead priority

// SPAM - LOW priority
        if (result.getIntent() == LeadIntent.SPAM) {

            result.setPriority(LeadPriority.LOW);
            result.setPriorityReason("Low priority: Spam enquiry");

       // COMPLAINT - HIGH priority
        } else if (result.getIntent() == LeadIntent.COMPLAINT) {

            result.setPriority(LeadPriority.HIGH);
            result.setPriorityReason("High priority: Customer complaint");

        // URGENT enquiry - HIGH priority
        } else if (text.contains("urgent")
                || text.contains("immediately")
                || text.contains("as soon as possible")
                || text.contains("emergency")) {

            result.setPriority(LeadPriority.HIGH);
            result.setPriorityReason("High priority: Urgent customer requirement");
            // HIGH budget - HIGH priority
        } else if (result.getBudget() != null
                && result.getBudget().compareTo(new BigDecimal("50000")) >= 0) {

            result.setPriority(LeadPriority.HIGH);
            result.setPriorityReason("High priority: High customer budget");

// GENERAL information - LOW priority
        } else if (text.contains("just checking")
                || text.contains("just browsing")
                || text.contains("no hurry")) {

            result.setPriority(LeadPriority.LOW);
            result.setPriorityReason("Low priority: General information enquiry");

// NORMAL enquiry - MEDIUM priority
        } else {

            result.setPriority(LeadPriority.MEDIUM);
            result.setPriorityReason("Medium priority: Normal customer enquiry");
        }
        // Generate draft reply based on customer language

// Tamil language detection
        if (rawText.contains("வணக்கம்")
                || rawText.contains("வேண்டும்")
                || rawText.contains("விலை")
                || rawText.contains("புகார்")
                || rawText.contains("சேதமடைந்த")
                || rawText.contains("பழுதான")
                || rawText.contains("புதுப்பிப்பு")
                || rawText.contains("என்ன நிலை")
                || rawText.contains("விளம்பர")
                || rawText.contains("பரிசு வென்ற")
                || rawText.contains("சேலை")
                || rawText.contains("சட்டை")
                || rawText.contains("நாளை")) {

            result.setDraftReply(
                    "வணக்கம்! உங்கள் விசாரணைக்கு நன்றி. எங்கள் குழு விரைவில் உங்களை தொடர்பு கொள்ளும்."
            );

// Hindi language detection
        } else if (rawText.contains("नमस्ते")
                || rawText.contains("चाहिए")
                || rawText.contains("कीमत")
                || rawText.contains("शिकायत")
                || rawText.contains("खराब")
                || rawText.contains("टूटा")
                || rawText.contains("अपडेट")
                || rawText.contains("क्या स्थिति")
                || rawText.contains("विज्ञापन")
                || rawText.contains("इनाम जीता")
                || rawText.contains("साड़ी")
                || rawText.contains("कमीज")
                || rawText.contains("कमीज़")
                || rawText.contains("जूते")) {

            result.setDraftReply(
                    "नमस्ते! आपकी पूछताछ के लिए धन्यवाद। हमारी टीम जल्द ही आपसे संपर्क करेगी।"
            );

// Default English reply
        } else {

            result.setDraftReply(
                    "Thank you for your enquiry. Our team will get back to you shortly."
            );
        }

        return result;
    }
}

