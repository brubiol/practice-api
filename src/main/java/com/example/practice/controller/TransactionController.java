package com.example.practice.controller;

import java.util.List;

import org.hibernate.resource.transaction.spi.TransactionStatus;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.practice.dto.CreateTransactionRequest;
import com.example.practice.dto.TransactionResponse;
import com.example.practice.dto.TransactionSummaryResponse;
import com.example.practice.dto.UpdateStatusRequest;
import com.example.practice.service.TransactionService;

import jakarta.validation.Valid;

//TODO
@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private TransactionService transactionService;

    public TransactionController(TransactionService transactionService){
        this.transactionService = transactionService;
    }

    // POST /api/transactions
    @PostMapping
    public ResponseEntity<TransactionResponse> createTransaction(@Valid @RequestBody CreateTransactionRequest createTransactionRequest) {
        
        return ResponseEntity.status(HttpStatus.CREATED).body(transactionService.createTransaction(createTransactionRequest));
    }

    // GET /api/transactions
    @GetMapping
    public ResponseEntity<List<TransactionResponse>> getAllTransactions(@RequestParam(required = false) TransactionStatus status, @RequestParam(required = false) String currency) {
        return ResponseEntity.ok(transactionService.getAllTransactions(status, currency));
    }

    // GET /api/transactions/summary
    @GetMapping("/summary")
    public ResponseEntity<TransactionSummaryResponse> getSummary() {

        return ResponseEntity.ok(transactionService.getSummary());
    }

    // GET /api/transactions/{id}
    @GetMapping("/{id}")
    public ResponseEntity<TransactionResponse> getTransactionById(@PathVariable Long id) {
        return ResponseEntity.ok(transactionService.getTransactionById(id));
    }

    // GET /api/transactions/reference/{referenceNumber}
    @GetMapping("/reference/{referenceNumber}")
    public ResponseEntity<TransactionResponse> getByReferenceNumber(@PathVariable String referenceNumber) {
        return ResponseEntity.ok(transactionService.getTransactionByReferenceNumber(referenceNumber));
    }

    // PUT /api/transactions/{id}/status
    @PutMapping("/{id}/status")
    public ResponseEntity<TransactionResponse> updateStatus(@PathVariable Long id, @Valid @RequestBody UpdateStatusRequest updateStatusRequest) {
        return ResponseEntity.ok(transactionService.updateStatus(id,updateStatusRequest));
    }

    // DELETE /api/transactions/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTransaction(@PathVariable Long id) {
        transactionService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
