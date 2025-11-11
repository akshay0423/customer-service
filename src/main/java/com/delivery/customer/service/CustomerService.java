package com.delivery.customer.service;

import com.delivery.customer.dto.AddressDTO;
import com.delivery.customer.dto.CustomerDTO;
import com.delivery.customer.dto.InternalAddressDTO;
import com.delivery.customer.exception.ResourceNotFoundException;
import com.delivery.customer.model.Address;
import com.delivery.customer.model.Customer;
import com.delivery.customer.repository.AddressRepository;
import com.delivery.customer.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final AddressRepository addressRepository;

    @Autowired
    public CustomerService(CustomerRepository customerRepository, AddressRepository addressRepository) {
        this.customerRepository = customerRepository;
        this.addressRepository = addressRepository;
    }

    // --- Customer Methods ---

    public Page<CustomerDTO> getAllCustomers(Pageable pageable) {
        return customerRepository.findAll(pageable).map(this::convertToCustomerDTO);
    }

    public CustomerDTO getCustomerById(Long customerId) {
        return customerRepository.findById(customerId)
                .map(this::convertToCustomerDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + customerId));
    }

    public CustomerDTO createCustomer(CustomerDTO customerDTO) {
        Customer customer = new Customer();
        customer.setName(customerDTO.getName());
        customer.setEmail(customerDTO.getEmail());
        customer.setPhone(customerDTO.getPhone());

        Customer savedCustomer = customerRepository.save(customer);
        return convertToCustomerDTO(savedCustomer);
    }


    public Page<AddressDTO> getAddressesForCustomer(Long customerId, Pageable pageable) {
        if (!customerRepository.existsById(customerId)) {
            throw new ResourceNotFoundException("Customer not found with id: " + customerId);
        }
        return addressRepository.findByCustomerCustomerId(customerId, pageable)
                .map(this::convertToAddDTO);
    }

    public AddressDTO addAddressToCustomer(Long customerId, AddressDTO addressDTO) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + customerId));

        Address address = new Address();
        address.setCustomer(customer);
        address.setLine1(addressDTO.getLine1());
        address.setArea(addressDTO.getArea());
        address.setCity(addressDTO.getCity());
        address.setPincode(addressDTO.getPincode());

        Address savedAddress = addressRepository.save(address);
        return convertToAddDTO(savedAddress);
    }


    public InternalAddressDTO getInternalAddressDetails(Long addressId) {
        Optional<Address> addressOpt = addressRepository.findById(addressId);

        if (addressOpt.isEmpty()) {
            return new InternalAddressDTO(addressId, null, null, false);
        }

        Address address = addressOpt.get();
        return new InternalAddressDTO(
                address.getAddressId(),
                address.getCustomer().getCustomerId(),
                address.getCity(),
                true
        );
    }


    private CustomerDTO convertToCustomerDTO(Customer customer) {
        CustomerDTO dto = new CustomerDTO();
        dto.setCustomerId(customer.getCustomerId());
        dto.setName(customer.getName());
        dto.setEmail(customer.getEmail());
        dto.setPhone(customer.getPhone());
        dto.setCreatedAt(customer.getCreatedAt());
        return dto;
    }

    private AddressDTO convertToAddDTO(Address address) {
        AddressDTO dto = new AddressDTO();
        dto.setAddressId(address.getAddressId());
        dto.setCustomerId(address.getCustomer().getCustomerId());
        dto.setLine1(address.getLine1());
        dto.setArea(address.getArea());
        dto.setCity(address.getCity());
        dto.setPincode(address.getPincode());
        dto.setCreatedAt(address.getCreatedAt());
        return dto;
    }
}