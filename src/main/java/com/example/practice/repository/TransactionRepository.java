package com.example.practice.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.practice.entity.Transaction;
import com.example.practice.entity.TransactionStatus;

// TODO: Add the following imports:
//   - com.example.practice.entity.Transaction
//   - com.example.practice.entity.TransactionStatus
//   - org.springframework.data.jpa.repository.JpaRepository
//   - java.util.List
//   - java.util.Optional

// TODO: Add @Repository annotation (optional — Spring detects it automatically from JpaRepository, but good to know)
@Repository
// TODO: Extend JpaRepository with the correct entity type and ID type
//   Hint: JpaRepository<Transaction, Long>

public interface TransactionRepository extends JpaRepository<Transaction, Long>{

    // TODO: Write a derived query method that checks if a transaction
    //       with the given referenceNumber exists.
    //   Return type: boolean
    //   Method name hint: existsBy...
    public boolean existsByReferenceNumber(String referenceNumber);


    // TODO: Write a derived query method that finds a transaction by referenceNumber.
    //   Return type: Optional<Transaction>
    //   Method name hint: findBy...
    public Optional<Transaction> findByReferenceNumber(String referenceNumber);

    // TODO: Write a derived query method that finds all transactions with a given status.
    //   Return type: List<Transaction>
    //   Method name hint: findBy...
    public List<Transaction> findByStatus(TransactionStatus status);

    // TODO: Write a derived query method that finds all transactions with a given currency.
    //   Return type: List<Transaction>. 
    //   Method name hint: findBy...
    public List<Transaction> findByCurrency(String currency);

    // TODO: Write a derived query method that finds transactions by BOTH status AND currency.
    //   Return type: List<Transaction>
    //   Method name hint: findBy...And...
    public List<Transaction> findByStatusAndCurrency(TransactionStatus status, String Currency);


}
