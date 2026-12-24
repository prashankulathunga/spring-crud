package com.shank.bank.customer_service_api.mapper;

import com.shank.bank.customer_service_api.dto.request.CustomerRequestDto;
import com.shank.bank.customer_service_api.dto.response.CustomerResponseDto;
import com.shank.bank.customer_service_api.entity.Customer;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class CustomerMapper {
    public Customer toCustomer(CustomerRequestDto dto) {
        return Customer.builder().customerId(UUID.randomUUID()).firstName(dto.getFirstName())
                .lastName(dto.getLastName()).email(dto.getEmail()).phone(dto.getPhone()).state(dto.getState())
                .street(dto.getStreet()).city(dto.getCity()).postalCode(dto.getPostalCode()).build();
    }

    public CustomerResponseDto toCustomerResponseDto(Customer c) {
        return CustomerResponseDto.builder().customerId(c.getCustomerId()).firstName(c.getFirstName())
                .lastName(c.getLastName()).email(c.getEmail()).phone(c.getPhone()).state(c.getState())
                .street(c.getStreet()).city(c.getCity()).postalCode(c.getPostalCode()).build();
    }

}
