package com.delivery.customer.dto;

public class InternalAddressDTO {
    private Long addressId;
    private Long customerId;
    private String city;
    private boolean exists;

    // Constructor
    public InternalAddressDTO(Long addressId, Long customerId, String city, boolean exists) {
        this.addressId = addressId;
        this.customerId = customerId;
        this.city = city;
        this.exists = exists;
    }

    // Getters and Setters
    public Long getAddressId() { return addressId; }
    public void setAddressId(Long addressId) { this.addressId = addressId; }
    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public boolean isExists() { return exists; }
    public void setExists(boolean exists) { this.exists = exists; }
}