package com.msoft.correncyconverter.serviceImpl;


import com.msoft.correncyconverter.Repository.ConversionHistoryRepository;
import com.msoft.correncyconverter.apiresponse.ApiResponse;
import com.msoft.correncyconverter.dto.ConversionResponseDto;
import com.msoft.correncyconverter.entity.ConversionHistory;
import com.msoft.correncyconverter.externalapiexception.ExternalApiException;
import com.msoft.correncyconverter.service.CurrencyService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.util.Locale;
import java.util.Random;

@Service
public class CurrencyServiceImpl implements CurrencyService {

    private final RestTemplate restTemplate;
    private final ConversionHistoryRepository conversionHistoryRepository;



    public CurrencyServiceImpl(RestTemplate restTemplate, ConversionHistoryRepository conversionHistoryRepository){
        this.restTemplate = restTemplate;
        this.conversionHistoryRepository =conversionHistoryRepository;
    }

    @Value("${currency.api.url}")
    private String apiUrl;

    @Value("${currency.api.key}")
    private String apiKey;

    @Override
    public ResponseEntity<ApiResponse<ConversionResponseDto>>
    convert(
            String getfrom,
             String convertto, BigDecimal amount) {

//        1. Normalize currency codes
        String from = getfrom.trim()
                .toUpperCase(Locale.ROOT);

        String to = convertto.trim()
                .toUpperCase(Locale.ROOT);

//      2.  Get the exchange rate
        BigDecimal rate = getExchangeRate(from,to);

//       3. Calculate the converted amount
        BigDecimal convertedAmount = amount
                .multiply(rate)
                .setScale(4, RoundingMode.HALF_UP);

//        4. Create conversion history
        ConversionHistory history
                = new ConversionHistory();
//        5. Save conversion
        history.setFromCurrency(from);
        history.setToCurrency(to);
        history.setAmount(amount);
        history.setConvertedAmount(convertedAmount);
        history.setExchangeRate(rate);
        conversionHistoryRepository.save(history);
//         6. return the response
        ConversionResponseDto responseDto
                = new ConversionResponseDto(history.getId(),
                history.getFromCurrency(),
                history.getToCurrency(),
                history.getAmount(),
                history.getConvertedAmount(),
                history.getExchangeRate()
        );
        return org.springframework.http.ResponseEntity.ok(
                ApiResponse.success(
                        "Currency converted successfully",responseDto
                )


        );
    }




    private BigDecimal getExchangeRate(String from, String to) {
//        Same currency means exchange rate is 1
        if (from.equals(to)) {
            return BigDecimal.ONE;
        }

//        Build the external API URL
        String url = UriComponentsBuilder
                .fromUriString(
                        apiUrl
//
                )
                .queryParam("access_key",apiKey)
//                .queryParam("base",from)
//                .queryParam("symbols",to)
                .queryParam("latest","latest")
                .queryParam("USD","USD")
                .build()
                .encode()
                .toUriString();
//        Call the exchange - rate API
        JsonNode response = restTemplate.getForObject(
                url,
                JsonNode.class
        );

//        Extract the exchange rate
        JsonNode rateNode = response ==null
                ? null
                : response.path("rates").path(to);
//        Validate the exchange rate
        if(rateNode == null
            || !rateNode.isNumber()
                || rateNode.decimalValue().signum()<=0){
            throw new ExternalApiException(
                    "No valid exchange rate was returned"
            );
        }


        return rateNode.decimalValue();
    }

    public String getLatestRates(String access_key){

        String url = UriComponentsBuilder
                .fromUriString(apiUrl)
                .queryParam("access_key",access_key)
                .toUriString();

        String response = restTemplate.getForObject(url, String.class);


        return response;
    }

    @Override
    public ResponseEntity<String> getLatestRatesOfResponseEntity(String accessKey) {

        String url = UriComponentsBuilder
                .fromUriString(apiUrl)
                .queryParam("access_key",accessKey)
                .toUriString();

        ResponseEntity<String> response
                = restTemplate.getForEntity(url,String.class);
        System.out.println(response.getBody());
        System.out.println(response.getStatusCode());
        System.out.println(response.getHeaders());
        return response;
    }

    @Override
    public ResponseEntity<ApiResponse<ConversionResponseDto>>
    convertEURToINR(String accessKey, BigDecimal amount,String toCurrency) {

        String url = UriComponentsBuilder
                .fromUriString(apiUrl)
                .queryParam("access_key",accessKey)
                .toUriString();
        ResponseEntity<String> response
                = restTemplate.getForEntity(url,String.class);

        ObjectMapper objectMapper = new ObjectMapper();

        JsonNode root = objectMapper.readTree(response.getBody());

        BigDecimal inrRate =
                root.path("rates").path(toCurrency ).decimalValue();

        BigDecimal convertedAmount = amount.multiply(inrRate);

        ConversionResponseDto responseDto
                = new ConversionResponseDto();
        responseDto.setAmount(amount);
        responseDto.setConvertedAmount(convertedAmount);
        responseDto.setFromCurrency("EUR");
        responseDto.setToCurrency(toCurrency);
        responseDto.setExchangeRate(inrRate);
        responseDto.setCreatedAt(Instant.now());

        Random random = new Random();
        responseDto.setTransactionId(random.nextLong(100));
        return org.springframework.http.ResponseEntity.ok(
                ApiResponse.success(
                        "Currency converted successfully",responseDto
                )


        );
    }


}
