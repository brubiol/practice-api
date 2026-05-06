package com.example.practice.entity;

import java.math.BigDecimal;
import java.text.DateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;

// TODO: Add the following imports (you must recall them from memory):
//   - jakarta.persistence.*
//   - java.math.BigDecimal
//   - java.time.LocalDateTime

// TODO: Add @Entity annotation
// TODO: Add @Table(name = "transactions") annotation
public class Transaction {

    // TODO: Add @Id annotation
    // TODO: Add @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // TODO: Add @Column(unique = true, nullable = false)
    @Column(unique = true, nullable = false)
    private String referenceNumber;

    // TODO: Add @Column(nullable = false)
    @Column(nullable = false)
    private String senderName;

    // TODO: Add @Column(nullable = false)
    @Column(nullable = false)
    private String receiverName;

    // TODO: Add @Column(nullable = false, precision = 19, scale = 4)
    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal amount;

    // TODO: Add @Column(nullable = false, length = 3)
    private String currency;

    // TODO: Add @Enumerated(EnumType.STRING)
    // TODO: Add @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransactionStatus status;

    // TODO: Add @Column(updatable = false)
    @Column(updatable = false)
    private LocalDateTime createdAt;

    // TODO: Add a @PrePersist method that:
    //   - sets createdAt to LocalDateTime.now() if it is null
    //   - sets status to PENDING if it is null
    // Hint: @PrePersist annotates a void method with no arguments
    @PrePersist
    public void  onCreate(){
        if(createdAt == null){
            createdAt = LocalDateTime.now();
        }
        if(status == null){
            status = TransactionStatus.PENDING;
        }
    }

    public Transaction(){

    }


    // TODO: Add a no-arg constructor (required by JPA)

    public Long getId(){
        return this.id;
    }

    public void setId(Long id){
        this.id = id;
    }
    
    // TODO: Add getters and setters for all fields
    //   getReferenceNumber / setReferenceNumber
    public String getreferenceNumber(){
        return this.referenceNumber;
    }

    public void setReferenceNumber(String referenceNumber){
        this.referenceNumber = referenceNumber;
    }
    //   getSenderName / setSenderName
    public String getSenderName(){
        return this.senderName;
    }
    public void setSenderName(String senderName){
        this.senderName = senderName;
    }
    //   getReceiverName / setReceiverName
    public String getReceiverName(){
        return this.receiverName;
    }
    public void setReceiverName(String receiverName){
        this.receiverName = receiverName;
    }
    //   getAmount / setAmount
    public BigDecimal getAmount(){
        return this.amount;
    }
    public void setAmount(BigDecimal amount){
        this.amount = amount;
    }
    //   getCurrency / setCurrency
    public String getCurrency(){
        return this.currency;
    }
    public void setCurrency(String currency){
        this.currency = currency;
    }
    //   getStatus / setStatus
    public TransactionStatus getStatus(){
        return this.status;
    }

    //   getCreatedAt / setCreatedAt
    public LocalDateTime getCreatedAt(){
        return this.createdAt;
    }
    public void setCreatedAt(LocalDateTime createdAt){
        this.createdAt = createdAt;
    }

    public void setStatus(TransactionStatus status2) {
        this.status = status2;
    }
}
