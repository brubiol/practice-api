package com.example.practice.dto;

import java.math.BigDecimal;
import java.util.Map;

import com.example.practice.entity.TransactionStatus;

// TODO: Add the following imports:
//   - com.example.practice.entity.TransactionStatus
//   - java.math.BigDecimal
//   - java.util.Map

public class TransactionSummaryResponse {

    // TODO: Declare these fields:
    private long totalCount;
    private BigDecimal totalAmount;
    private Map<TransactionStatus, Long> countByStatus;
    private Map<String, BigDecimal> totalAmountByCurrency;

    // TODO: Add a constructor that accepts all four fields above
    //   public TransactionSummaryResponse(long totalCount, BigDecimal totalAmount,
    //                                     Map<TransactionStatus, Long> countByStatus,
    //                                     Map<String, BigDecimal> totalAmountByCurrency) { ... }
    public TransactionSummaryResponse(long totalCount,BigDecimal totalAmount, Map<TransactionStatus, Long> countByStatus, Map<String, BigDecimal>totalAmountByCurrency){
        this.totalCount =totalCount;
        this.totalAmount = totalAmount;
        this.countByStatus = countByStatus;
        this.totalAmountByCurrency = totalAmountByCurrency;
    }

    // TODO: Add getters for all fields
    public long getTotalCount(){
        return this.totalCount;
    }

    public BigDecimal totalAmount(){
        return this.totalAmount;
    }
    public Map<TransactionStatus, Long> getCountByStatus(){
        return this.countByStatus;
    }

    public Map<String, BigDecimal> getTotalAmountByCurrency(){
        return this.totalAmountByCurrency;
    }


}
