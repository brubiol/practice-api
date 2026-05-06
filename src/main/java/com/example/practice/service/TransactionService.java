package com.example.practice.service;

import java.util.List;

import com.example.practice.dto.CreateTransactionRequest;
import com.example.practice.dto.TransactionResponse;
import com.example.practice.dto.TransactionSummaryResponse;
import com.example.practice.dto.UpdateStatusRequest;
import com.example.practice.entity.Transaction;
import com.example.practice.entity.TransactionStatus;

// TODO: Add the following imports:
//   - com.example.practice.dto.CreateTransactionRequest
//   - com.example.practice.dto.TransactionResponse
//   - com.example.practice.dto.TransactionSummaryResponse
//   - com.example.practice.dto.UpdateStatusRequest
//   - com.example.practice.entity.TransactionStatus
//   - java.util.List

public interface TransactionService {

    // TODO: Declare a method that accepts a CreateTransactionRequest
    //       and returns a TransactionResponse
    //   Hint: createTransaction(...)
    public TransactionResponse createTransaction(CreateTransactionRequest createTransactionRequest);

    // TODO: Declare a method that returns all transactions as a List<TransactionResponse>
    //       It should accept optional filter parameters: status and currency (both nullable)
    //   Hint: getAllTransactions(TransactionStatus status, String currency)
    public List<TransactionResponse>getAllTransactions(org.hibernate.resource.transaction.spi.TransactionStatus status, String currency);

    // TODO: Declare a method that finds a transaction by id (Long)
    //       and returns a TransactionResponse, or throws if not found
    //   Hint: getTransactionById(Long id)
    public TransactionResponse getTransactionById(Long id);

    // TODO: Declare a method that updates the status of a transaction by id
    //       It accepts an id (Long) and an UpdateStatusRequest
    //       and returns a TransactionResponse
    //   Hint: updateStatus(Long id, UpdateStatusRequest request)
    public TransactionResponse updateStatus(Long id, UpdateStatusRequest request);

    // TODO: Declare a method that deletes a transaction by id (Long)
    //       Return type should be void
    //   Hint: deleteById(Long id)
    public void deleteById(Long id);

    // TODO: Declare a method that finds a transaction by referenceNumber (String)
    //       and returns a TransactionResponse, or throws if not found
    //   Hint: getByReferenceNumber(String referenceNumber)
    public TransactionResponse getTransactionByReferenceNumber(String referenceNumber);

    // TODO: Declare a method that returns a TransactionSummaryResponse
    //       with aggregate stats across all transactions
    //   Hint: getSummary()

    public TransactionSummaryResponse getSummary();
}
