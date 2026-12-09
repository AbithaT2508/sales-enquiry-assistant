
package com.salesassistant.enquiry.repository;

import com.salesassistant.enquiry.entity.Enquiry;
import com.salesassistant.enquiry.entity.EnquiryChannel;
import com.salesassistant.enquiry.entity.EnquiryStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EnquiryRepository extends JpaRepository<Enquiry, Long> {

    List<Enquiry> findByStatus(EnquiryStatus status);

    List<Enquiry> findByChannel(EnquiryChannel channel);

}


