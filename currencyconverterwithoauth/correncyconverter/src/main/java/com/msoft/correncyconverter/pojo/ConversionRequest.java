package com.msoft.correncyconverter.pojo;

import jakarta.persistence.Column;

import java.math.BigDecimal;
import java.util.Date;

public class ConversionRequest {

    private Long id;
    private String fromCurrency;
    private String toCurrency;
    private BigDecimal amount;
    private BigDecimal exchangeRate;
    private BigDecimal convertedAmount;
    private Date createdAt;

    public Long getId(){
        return id;
    }

    public void setId(Long id){
        this.id = id;
    }

    public String getFromCurrency(){
        return fromCurrency;
    }

    public void setFromCurrency(String fromCurrency){
        this.fromCurrency = fromCurrency;
    }

    public String getToCurrency(){
        return toCurrency;
    }

    public void setToCurrency(String toCurrency){
        this.toCurrency = toCurrency;
    }

    public BigDecimal getAmount(){
        return amount;
    }

    public void setAmount(BigDecimal amount){
        this.amount =amount;
    }

    public BigDecimal getExchangeRate(){
        return exchangeRate;
    }

    public void setExchangeRate(BigDecimal exchangeRate ){
        this.exchangeRate =exchangeRate;
    }

    public BigDecimal getConvertedAmount(){
        return convertedAmount;
    }

    public void setConvertedAmount(BigDecimal convertedAmount){
        this.convertedAmount = convertedAmount;
    }
}
