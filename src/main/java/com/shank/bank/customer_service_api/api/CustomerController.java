package com.shank.bank.customer_service_api.api;

import java.util.UUID;

import com.shank.bank.customer_service_api.repository.pagination.CustomerPaginationDto;
import org.springframework.web.bind.annotation.*;
import com.shank.bank.customer_service_api.dto.request.CustomerRequestDto;
import com.shank.bank.customer_service_api.dto.response.CustomerResponseDto;
import com.shank.bank.customer_service_api.service.CustomerService;
import lombok.RequiredArgsConstructor;

// http://localhost:8081/api/v1/customers/

@RestController
@RequestMapping("api/v1/customers")
@RequiredArgsConstructor
public class CustomerController {
    private final CustomerService customerService;

    @PostMapping
    public String createCustomer(@RequestBody CustomerRequestDto dto) {
        customerService.createCustomer(dto);
        return "Customer saved " + dto.getFirstName();
    }

    @PutMapping("/{uuid}")
    public String updateCustomer(@RequestBody CustomerRequestDto dto, @PathVariable UUID uuid) {

        customerService.updateCustomer(dto, uuid);
        return "Customer updated!" + dto.getFirstName();
    }

    @DeleteMapping("/{uuid}")
    public String deleteCustomer(@PathVariable UUID uuid) {
        customerService.deleteCustomer(uuid);
        return "Customer delete " + uuid;
    }

    @GetMapping("/{email}")
    public String findCustomer(@PathVariable String email) {
        CustomerResponseDto customer = customerService.findCustomer(email);

        if (customer != null) {
            return customer.toString();
        }

        return "Customer not found!";
    }

    @GetMapping(path = "/all-customers")
    public String searchAllCustomers(@RequestParam String searchText, @RequestParam int page, @RequestParam int size){
        CustomerPaginationDto allCustomers = customerService.searchAllCustomers(searchText, page, size);
        return allCustomers.toString();
    }

}
