package com.example.smart_order_processing.dto;

import lombok.Data;

@Data
public class OrderRequest {

    private String customerName;

    private String productName;

    private Integer quantity;

    private Double price;
}
