package com.example.practice.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class CreateTransactionRequest {
    @NotBlank(message = "referenceNumber must be included")
    private String referenceNumber;

    @NotBlank(message = "SenderName must be included")
    private String senderName;

    @NotBlank(message = "receiverName must be included")
    private String receiverName;

    @NotBlank(message = "amount must be included")
    @Positive(message= "amount must be positive")
    private BigDecimal amount;
    
    @NotBlank(message = "currency must be included")
    private String currency;


    public BigDecimal getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }
    
    public String getReceiverName() {
        return receiverName;
    }
    public String getSenderName() {
        return senderName;
    }
    public String getReferenceNumber() {
        return referenceNumber;
    }
}
