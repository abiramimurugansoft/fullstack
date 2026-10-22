package com.msoft.correncyconverter.dto;

import java.math.BigDecimal;
import java.time.Instant;

public class ConversionResponseDto {
   private Long transactionId;
   private String fromCurrency;
   private String toCurrency;
   private BigDecimal amount;
   private BigDecimal exchangeRate;
   private BigDecimal convertedAmount;
   private Instant createdAt;

   public ConversionResponseDto(){}


   public ConversionResponseDto
           (
                   Long transactionId,
                   String fromCurrency,
            String toCurrency,
            BigDecimal amount,
            BigDecimal convertedAmount,
            BigDecimal exchangeRate) {
      this.transactionId = transactionId;
      this.fromCurrency =fromCurrency;
      this.toCurrency = toCurrency;
      this.amount = amount;
      this.exchangeRate = exchangeRate;
      this.convertedAmount = convertedAmount;
   }

   public Long getTransactionId() {
      return transactionId;
   }

   public void setTransactionId(Long transactionId) {
      this.transactionId = transactionId;
   }

   public String getFromCurrency() {
      return fromCurrency;
   }

   public void setFromCurrency(String fromCurrency) {
      this.fromCurrency = fromCurrency;
   }

   public String getToCurrency() {
      return toCurrency;
   }

   public void setToCurrency(String toCurrency) {
      this.toCurrency = toCurrency;
   }

   public BigDecimal getAmount() {
      return amount;
   }

   public void setAmount(BigDecimal amount) {
      this.amount = amount;
   }

   public BigDecimal getExchangeRate() {
      return exchangeRate;
   }

   public void setExchangeRate(BigDecimal exchangeRate) {
      this.exchangeRate = exchangeRate;
   }

   public BigDecimal getConvertedAmount() {
      return convertedAmount;
   }

   public void setConvertedAmount(BigDecimal convertedAmount) {
      this.convertedAmount = convertedAmount;
   }

   public Instant getCreatedAt() {
      return createdAt;
   }

   public void setCreatedAt(Instant createdAt) {
      this.createdAt = createdAt;
   }
}
