package com.example.auth.controller;

import com.example.auth.model.ServiceItem;
import com.example.auth.repository.ServiceRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/services")
@RequiredArgsConstructor
public class ServiceController {

    private final ServiceRepository serviceRepository;

    public ServiceController(ServiceRepository serviceRepository) {
		super();
		this.serviceRepository = serviceRepository;
	}

	@GetMapping
    public List<ServiceItem> getServices(@RequestParam Long subCategoryId) {
        return serviceRepository.findBySubCategoryId(subCategoryId);
    }
}

