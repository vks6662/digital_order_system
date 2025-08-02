package com.order.digital.checkout.service.dto;

import lombok.Data;

@Data
public class CheckoutRequest {
    private Long userId;
    private Long productId;
    private int quantity;
}
