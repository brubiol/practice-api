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

    public static TransactionResponse createTransactionResponse(Transaction transaction){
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
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getReferenceNumber() {
        return referenceNumber;
    }
    public void setReferenceNumber(String referenceNumber) {
        this.referenceNumber = referenceNumber;
    }
    public String getSenderName() {
        return senderName;
    }
    public void setSenderName(String senderName) {
        this.senderName = senderName;
    }
    public String getReceiverName() {
        return receiverName;
    }
    public void setReceiverName(String receiverName) {
        this.receiverName = receiverName;
    }
    public BigDecimal getAmount() {
        return amount;
    }
    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
    public String getCurrency() {
        return currency;
    }
    public void setCurrency(String currency) {
        this.currency = currency;
    }
    public TransactionStatus getStatus() {
        return status;
    }
    public void setStatus( TransactionStatus status) {
        this.status = status;
    }
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

}
