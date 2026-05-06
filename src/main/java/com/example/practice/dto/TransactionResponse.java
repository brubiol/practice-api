package com.example.practice.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.example.practice.entity.Transaction;
import com.example.practice.entity.TransactionStatus;

// TODO: Add the following imports:
//   - com.example.practice.entity.Transaction
//   - com.example.practice.entity.TransactionStatus
//   - java.math.BigDecimal
//   - java.time.LocalDateTime

public class TransactionResponse {

    // TODO: Declare these fields:
    private Long id;
    private String referenceNumber;
    private String senderName;
    private String receiverName;
    private BigDecimal amount;
    private String currency;
    private TransactionStatus status;
    private LocalDateTime createdAt;

    // TODO: Add a static factory method:
    //   public static TransactionResponse from(Transaction transaction) {
    //       TransactionResponse response = new TransactionResponse();
    //       // map each field from transaction to response
    //       return response;
    //   }

    public static TransactionResponse creatTransactionResponse(Transaction transaction){
        TransactionResponse response = new TransactionResponse();
        response.id = transaction.getId();
        response.referenceNumber = transaction.getreferenceNumber();
        response.senderName = transaction.getSenderName();
        response.receiverName = transaction.getReceiverName();
        response.amount = transaction.getAmount();
        response.currency = transaction.getCurrency();
        response.status = transaction.getStatus();
        response.createdAt = transaction.getCreatedAt();
        return response;
    }

    // TODO: Add getters for all fields (no setters needed for a response DTO,
    //       but you may add setters if your from() method needs them)
    
}
