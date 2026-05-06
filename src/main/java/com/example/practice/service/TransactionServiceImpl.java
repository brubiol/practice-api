package com.example.practice.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.example.practice.dto.CreateTransactionRequest;
import com.example.practice.dto.TransactionResponse;
import com.example.practice.dto.TransactionSummaryResponse;
import com.example.practice.dto.UpdateStatusRequest;
import com.example.practice.entity.TransactionStatus;
import com.example.practice.entity.Transaction;
import com.example.practice.exception.BadRequestException;
import com.example.practice.exception.DuplicateResourceException;
import com.example.practice.exception.ResourceNotFoundException;
import com.example.practice.repository.TransactionRepository;

public class TransactionServiceImpl implements TransactionService {

    private TransactionRepository repository;

    public TransactionServiceImpl(TransactionRepository repository) {
        this.repository = repository;
    }

    @Override
    public TransactionResponse createTransaction(CreateTransactionRequest request) {
        if(repository.existsByReferenceNumber(request.getReferenceNumber())){
            throw new DuplicateResourceException("this transaction already exists");
        }

        Transaction transaction = new Transaction();
        transaction.setReferenceNumber(request.getReferenceNumber());
        transaction.setSenderName(request.getSenderName());
        transaction.setReceiverName(request.getReceiverName());
        transaction.setAmount(request.getAmount());
        transaction.setCurrency(request.getCurrency());

        Transaction saved = repository.save(transaction);
        return TransactionResponse.createTransactionResponse(saved);
    }

    @Override
    public List<TransactionResponse> getAllTransactions(TransactionStatus status, String currency) {
        List<Transaction> results;
        if(status != null && currency != null){
            results = repository.findByStatusAndCurrency(status, currency);
        }else if(status != null){
            results = repository.findByStatus(status);
        }else if(currency != null){
            results = repository.findByCurrency(currency);
        }else{
            results = repository.findAll();
        }
        return results.stream().map(TransactionResponse:: createTransactionResponse).toList();

    }

    @Override
    public TransactionResponse getTransactionById(Long id) {
       Transaction transaction = repository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Transaction with id not found"));
       return TransactionResponse.createTransactionResponse(transaction);
    }

    @Override
    public TransactionResponse updateStatus(Long id, UpdateStatusRequest request) {
        Transaction transaction = repository.findById(id).orElseThrow(() ->  new ResourceNotFoundException("There is no transaction with this id"));
        transaction.setStatus(request.getStatus());
        repository.save(transaction);
        return TransactionResponse.createTransactionResponse(transaction);
    }

    @Override
    public void deleteById(Long id) {
        Transaction transaction = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("There is no transaction with this id"));
        repository.delete(transaction);
    }

    @Override
    public TransactionResponse getByReferenceNumber(String referenceNumber) {
        Transaction transaction = repository.findByReferenceNumber(referenceNumber).orElseThrow(() -> new ResourceNotFoundException("There is no transaction with this id"));
        return TransactionResponse.createTransactionResponse(transaction);
    }

    @Override
    public TransactionSummaryResponse getSummary() {
        List<Transaction> all = repository.findAll();

        long totalCount = all.size();

        BigDecimal totalAmount = all.stream()
            .map(Transaction::getAmount)
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        Map<TransactionStatus, Long> countByStatus = all.stream()
            .collect(Collectors.groupingBy(Transaction::getStatus, Collectors.counting()));

        Map<String, BigDecimal> totalAmountByCurrency = all.stream()
            .collect(Collectors.groupingBy(
                Transaction::getCurrency,
                Collectors.reducing(BigDecimal.ZERO, Transaction::getAmount, BigDecimal::add)
            ));

        return new TransactionSummaryResponse(totalCount, totalAmount, countByStatus, totalAmountByCurrency);
    }
}
