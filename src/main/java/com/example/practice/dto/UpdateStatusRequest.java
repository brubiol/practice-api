package com.example.practice.dto;

import org.springframework.transaction.TransactionStatus;

import jakarta.validation.constraints.NotNull;

// TODO: Add the following imports:
//   - jakarta.validation.constraints.NotNull
//   - com.example.practice.entity.TransactionStatus

public class UpdateStatusRequest {

    @NotNull
    private TransactionStatus status;


    // TODO: Add getter and setter for status
    public TransactionStatus getStatus() {
        return status;
    }
    public void setStatus(TransactionStatus status) {
        this.status = status;
    }
}
