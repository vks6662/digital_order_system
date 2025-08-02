package com.order.digital.checkout.service.service;

import com.order.digital.checkout.service.dto.CheckoutRequest;
import com.order.digital.checkout.service.dto.CheckoutResponse;
import org.springframework.stereotype.Service;

@Service
public class CheckoutService {

    public CheckoutResponse processCheckout(CheckoutRequest request) {
        // You can add calls to ProductService, OrderService, UserService using Feign here
        // For now, return dummy response
        return CheckoutResponse.builder()
                .status("SUCCESS")
                .message("Checkout processed successfully!")
                .build();
    }
}
