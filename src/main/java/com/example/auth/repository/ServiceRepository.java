package com.example.auth.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.auth.model.ServiceItem;

public interface ServiceRepository extends JpaRepository<ServiceItem, Long> {
    List<ServiceItem> findBySubCategoryId(Long subCategoryId);
}
