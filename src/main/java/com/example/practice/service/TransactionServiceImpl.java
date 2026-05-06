package com.example.practice.service;

import com.example.practice.exception.DuplicateResourceException;
import com.example.practice.repository.TransactionRepository;

public class TransactionServiceImpl implements TransactionService {

    private TransactionRepository repository;

    public TransactionServiceImpl(TransactionRepository repository) {
        this.repository = repository;
    }

    @Override
    public TransactionResponse createTransaction(CreateTransactionRequest request) {
        return null;
    }

    @Override
    public List<TransactionResponse> getAllTransactions(TransactionStatus status, String currency) {
        return null;
    }

    @Override
    public TransactionResponse getTransactionById(Long id) {
        return null;
    }

    @Override
    public TransactionResponse updateStatus(Long id, UpdateStatusRequest request) {
        return null;
    }

    @Override
    public void deleteById(Long id) {
    }

    @Override
    public TransactionResponse getByReferenceNumber(String referenceNumber) {
        return null;
    }

    @Override
    public TransactionSummaryResponse getSummary() {
        return null;
    }
}
