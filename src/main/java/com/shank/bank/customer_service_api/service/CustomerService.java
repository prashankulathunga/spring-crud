package com.shank.bank.customer_service_api.service;

import java.util.UUID;

import com.shank.bank.customer_service_api.dto.request.CustomerRequestDto;
import com.shank.bank.customer_service_api.dto.response.CustomerResponseDto;
import com.shank.bank.customer_service_api.repository.pagination.CustomerPaginationDto;

public interface CustomerService {
    public void createCustomer(CustomerRequestDto dto);

    public void updateCustomer(CustomerRequestDto dto, UUID uuid);

    public void deleteCustomer(UUID uuid);

    public CustomerResponseDto findCustomer(String userName);

    public CustomerPaginationDto searchAllCustomers(String searchText, int page, int size);

}
