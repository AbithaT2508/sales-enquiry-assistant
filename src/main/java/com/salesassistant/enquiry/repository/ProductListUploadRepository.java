package com.salesassistant.enquiry.repository;

import com.salesassistant.enquiry.entity.ProductListUpload;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductListUploadRepository
        extends JpaRepository<ProductListUpload, Long> {

    List<ProductListUpload> findByUploadedById(Long userId);

}