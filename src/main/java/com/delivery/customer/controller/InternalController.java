package com.delivery.customer.controller;

import com.delivery.customer.dto.InternalAddressDTO;
import com.delivery.customer.service.CustomerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/internal")
@Tag(name = "Internal Validation", description = "Internal API for service-to-service communication")
public class InternalController {

    private final CustomerService customerService;

    @Autowired
    public InternalController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping("/addresses/{addressId}")
    @Operation(summary = "Get lightweight address details for validation",
            description = "Called by Order Service. Checks if address exists and returns its city and customerId.")
    @ApiResponse(responseCode = "200", description = "Returns address details. 'exists' will be false if not found.")
    public InternalAddressDTO getAddressForValidation(@PathVariable Long addressId) {
        return customerService.getInternalAddressDetails(addressId);
    }
}