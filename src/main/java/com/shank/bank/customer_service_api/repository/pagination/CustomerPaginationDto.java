package com.shank.bank.customer_service_api.repository.pagination;

import com.shank.bank.customer_service_api.dto.response.CustomerResponseDto;
import lombok.*;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@ToString
public class CustomerPaginationDto {
    private List<CustomerResponseDto> dataList;
    private Long dataCount;
}
