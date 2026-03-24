package com.quickbite.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderRequest {

    private Long userId;
    private Long restaurantId;
    private Double totalAmount;
    private String status;
    private String deliveryAddress;
}
