package com.shank.bank.customer_service_api.dto.response;

import java.util.UUID;

import jakarta.persistence.Column;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@ToString
public class CustomerResponseDto {
    private UUID customerId;
    private String firstName;
    private String lastName;
    @Column(unique = true)
    private String email;
    private String phone;
    private String state;
    private String street;
    private String city;
    private Integer postalCode;
}
