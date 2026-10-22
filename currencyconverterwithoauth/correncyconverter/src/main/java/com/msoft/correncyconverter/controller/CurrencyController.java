package com.msoft.correncyconverter.controller;


import com.msoft.correncyconverter.apiresponse.ApiResponse;
import com.msoft.correncyconverter.dto.ConversionResponseDto;
import com.msoft.correncyconverter.pojo.ConversionRequest;
import com.msoft.correncyconverter.service.CurrencyService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
public class CurrencyController {

    private final CurrencyService currencyService;

    public CurrencyController(CurrencyService currencyService)
    {
        this.currencyService = currencyService;
    }

    @PostMapping("/convertApi")
    public ResponseEntity<ApiResponse<ConversionResponseDto>> convert(
            @Valid @RequestParam String from,
            @RequestParam String to,
            @RequestParam BigDecimal amount
    ){
        return currencyService.convert(from,to,amount);
    }

    @PostMapping("/getlatest")
    public String getLatestRates(
            @RequestParam String access_key
    ){
        return currencyService.getLatestRates(access_key);
    }


    @PostMapping("/getlatestByEntity")
    public ResponseEntity<String> getLatestRatesByResponseEntity(
            @RequestParam String access_key
    ){
        return currencyService.getLatestRatesOfResponseEntity(access_key);
    }

//    convert eur to inr

    @GetMapping("/convertEurToINR")
    public ResponseEntity<ApiResponse<ConversionResponseDto>> convertEurToINR(
            @RequestParam String access_key, BigDecimal amount, String toCurrency

    ){
        return currencyService.convertEURToINR(access_key,amount,toCurrency);
    }





}
