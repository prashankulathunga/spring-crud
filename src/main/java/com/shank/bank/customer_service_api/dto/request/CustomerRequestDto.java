package com.shank.bank.customer_service_api.dto.request;

import jakarta.persistence.Column;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class CustomerRequestDto {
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
