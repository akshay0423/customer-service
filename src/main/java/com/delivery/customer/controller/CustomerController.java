package com.delivery.customer.controller;

import com.delivery.customer.dto.AddressDTO;
import com.delivery.customer.dto.CustomerDTO;
import com.delivery.customer.service.CustomerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/customers")
@Tag(name = "Customer Management", description = "Public API for managing customers and addresses")
public class CustomerController {

    private final CustomerService customerService;

    @Autowired
    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping
    @Operation(summary = "Create a new customer")
    public ResponseEntity<CustomerDTO> createCustomer(@Valid @RequestBody CustomerDTO customerDTO) {
        CustomerDTO createdCustomer = customerService.createCustomer(customerDTO);
        return new ResponseEntity<>(createdCustomer, HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "List all customers", description = "Get a paginated list of all customers.")
    public Page<CustomerDTO> getAllCustomers(@PageableDefault(size = 20) Pageable pageable) {
        return customerService.getAllCustomers(pageable);
    }

    @GetMapping("/{customerId}")
    @Operation(summary = "Get customer by ID")
    public CustomerDTO getCustomerById(@PathVariable Long customerId) {
        return customerService.getCustomerById(customerId);
    }

    @PostMapping("/{customerId}/addresses")
    @Operation(summary = "Add an address to a customer")
    public ResponseEntity<AddressDTO> addAddress(
            @PathVariable Long customerId,
            @Valid @RequestBody AddressDTO addressDTO) {
        AddressDTO createdAddress = customerService.addAddressToCustomer(customerId, addressDTO);
        return new ResponseEntity<>(createdAddress, HttpStatus.CREATED);
    }

    @GetMapping("/{customerId}/addresses")
    @Operation(summary = "Get all addresses for a customer")
    public Page<AddressDTO> getAddressesForCustomer(
            @PathVariable Long customerId,
            @PageableDefault(size = 10) Pageable pageable) {
        return customerService.getAddressesForCustomer(customerId, pageable);
    }
}