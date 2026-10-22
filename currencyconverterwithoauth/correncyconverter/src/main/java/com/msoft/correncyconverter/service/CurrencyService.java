package com.msoft.correncyconverter.service;

import com.msoft.correncyconverter.apiresponse.ApiResponse;
import com.msoft.correncyconverter.dto.ConversionResponseDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;

public interface CurrencyService {
    public ResponseEntity<ApiResponse<ConversionResponseDto>>
    convert(
            @Valid String from,@Valid String to,@Valid BigDecimal amount
    );


    String getLatestRates(String access_key);

    ResponseEntity<String> getLatestRatesOfResponseEntity(String accessKey);

    ResponseEntity<ApiResponse<ConversionResponseDto>>
    convertEURToINR(String accessKey, BigDecimal amount, String toCurrency);
}
