package com.shank.bank.customer_service_api.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.shank.bank.customer_service_api.entity.Customer;
import com.shank.bank.customer_service_api.mapper.CustomerMapper;
import com.shank.bank.customer_service_api.repository.CustomerRepository;
import com.shank.bank.customer_service_api.repository.pagination.CustomerPaginationDto;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import com.shank.bank.customer_service_api.dto.request.CustomerRequestDto;
import com.shank.bank.customer_service_api.dto.response.CustomerResponseDto;
import com.shank.bank.customer_service_api.service.CustomerService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;

    @Override
    public void createCustomer(CustomerRequestDto dto) {
        customerRepository.save(customerMapper.toCustomer(dto));
    }

    @Override
    public void updateCustomer(CustomerRequestDto dto, UUID uuid) {
        Optional<Customer> isSelectedCustomer = customerRepository.customerFindById(uuid);

        if (isSelectedCustomer.isEmpty()) {
            System.out.print("Must pass error");
            return;
        }

        Customer customer = isSelectedCustomer.get();

        customer.setFirstName(dto.getFirstName());
        customer.setLastName(dto.getLastName());
        customer.setEmail(dto.getEmail());
        customer.setPhone(dto.getPhone());
        customer.setState(dto.getState());
        customer.setStreet(dto.getStreet());
        customer.setCity(dto.getCity());
        customer.setPostalCode(dto.getPostalCode());

        customerRepository.save(customer);
    }

    @Override
    public void deleteCustomer(UUID uuid) {
        customerRepository.deleteById(uuid);
    }

    @Override
    public CustomerResponseDto findCustomer(String email) {
        Optional<Customer> isSelectedCustomer = customerRepository.CustomerFindByUsername(email);

        if (isSelectedCustomer.isEmpty()) {
            System.out.print("Must pass error");
            return null;
        }

        Customer customer = isSelectedCustomer.get();
        return customerMapper.toCustomerResponseDto(customer);
    }

    @Override
    public CustomerPaginationDto searchAllCustomers(String searchText, int page, int size) {
        List<Customer> allCustomers = customerRepository
                .searchAllCustomers("%" + searchText + "%", PageRequest.of(page, size));

        List<CustomerResponseDto> list = new ArrayList<>();

        for (Customer c : allCustomers) {
            list.add(customerMapper.toCustomerResponseDto(c));
        }
        Long count = customerRepository.countAll("%" + searchText + "%");

        return CustomerPaginationDto.builder().dataList(list).dataCount(count).build();
    }
}
