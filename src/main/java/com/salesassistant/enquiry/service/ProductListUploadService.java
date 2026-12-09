package com.salesassistant.enquiry.service;

import com.salesassistant.enquiry.entity.ProductListUpload;
import com.salesassistant.enquiry.repository.ProductListUploadRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductListUploadService {

    private final ProductListUploadRepository productListUploadRepository;

    public ProductListUploadService(
            ProductListUploadRepository productListUploadRepository) {
        this.productListUploadRepository = productListUploadRepository;
    }
    public ProductListUpload saveUpload(ProductListUpload upload) {
        return productListUploadRepository.save(upload);
    }
    public List<ProductListUpload> getUploadsByManager(Long managerId) {
        return productListUploadRepository.findByUploadedById(managerId);
    }
}
