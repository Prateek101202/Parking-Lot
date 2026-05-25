package org.example.model.request;

import org.example.model.enums.PaymentMethod;

import java.math.BigDecimal;

public class PaymentRequest {
    private String ticketId;
    private BigDecimal price;
    private PaymentMethod paymentMethod;
}
