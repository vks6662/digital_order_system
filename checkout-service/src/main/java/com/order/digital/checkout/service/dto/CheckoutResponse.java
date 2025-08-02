package com.order.digital.checkout.service.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CheckoutResponse {
    private String status;
    private String message;
}
