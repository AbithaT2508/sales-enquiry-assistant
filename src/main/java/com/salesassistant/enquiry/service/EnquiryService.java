package com.salesassistant.enquiry.service;

import com.salesassistant.enquiry.entity.Enquiry;
import com.salesassistant.enquiry.entity.EnquiryChannel;
import com.salesassistant.enquiry.repository.EnquiryRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import com.salesassistant.enquiry.repository.CustomerRepository;
import com.salesassistant.enquiry.entity.Customer;
import org.springframework.web.server.ResponseStatusException;

@Service
public class EnquiryService {

    private final EnquiryRepository enquiryRepository;

    private final CustomerRepository customerRepository;

    public EnquiryService(EnquiryRepository enquiryRepository, CustomerRepository customerRepository) {
        this.enquiryRepository = enquiryRepository;
        this.customerRepository = customerRepository;

    }
    public Customer findExistingCustomer(String phone) {

        return customerRepository.findByPhone(phone)
                .orElse(null);
    }
    public Customer findOrCreateCustomer(String phone, String name) {

        if (phone == null || phone.isBlank()) {
            return null;
        }

        Customer existingCustomer = findExistingCustomer(phone);

        if (existingCustomer != null) {

            if (name != null && !name.isBlank()
                    && (existingCustomer.getName() == null
                    || existingCustomer.getName().isBlank())) {

                existingCustomer.setName(name);
                return customerRepository.save(existingCustomer);
            }

            return existingCustomer;
        }

        Customer newCustomer = new Customer(name, phone, null);

        return customerRepository.save(newCustomer);
    }
    public Enquiry saveEnquiry(Enquiry enquiry) {
        return enquiryRepository.save(enquiry);
    }

    public Enquiry createEnquiry(String rawText, EnquiryChannel channel) {

        Enquiry enquiry = new Enquiry(rawText, channel);

        return enquiryRepository.save(enquiry);
    }
    public Enquiry getEnquiryById(Long id) {
        return enquiryRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Enquiry not found with id: " + id
                ));
    }
}