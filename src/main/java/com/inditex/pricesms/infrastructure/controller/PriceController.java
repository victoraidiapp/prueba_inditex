package com.inditex.pricesms.infrastructure.controller;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.inditex.pricesms.application.prices.GetPriceUseCase;
import com.inditex.pricesms.domain.price.dto.PriceQuery;
import com.inditex.pricesms.infrastructure.controller.dto.PriceRS;
import com.inditex.pricesms.infrastructure.controller.mapper.PriceRSMapper;

import jakarta.validation.constraints.Pattern;
import lombok.RequiredArgsConstructor;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/prices")
@Validated
@RequiredArgsConstructor
public class PriceController {

    private static final String DATE_TIME_PATTERN = "yyyy-MM-dd HH:mm";
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern(DATE_TIME_PATTERN);

    private final GetPriceUseCase getPriceUseCase;
    private final PriceRSMapper priceRSMapper;

    @GetMapping("/{brandId}/{productId}/{queryDate}")
    public ResponseEntity<PriceRS> getPrice(
            @PathVariable Long brandId, 
            @PathVariable Long productId, 
            @PathVariable @Pattern(
                regexp = "\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}",
                message = "El campo fecha debe seguir el formato: yyyy-MM-dd HH:mm"
            ) String queryDate) {
        
        log.info("GET /prices/{}/{}/{}", brandId, productId, queryDate);
        
        LocalDateTime parsedDateTime = LocalDateTime.parse(queryDate, DATE_TIME_FORMATTER);
        
        var priceQuery = PriceQuery.builder()
                .brandId(brandId)
                .productId(productId)
                .queryDate(parsedDateTime)
                .build();
        
        var priceOptional = getPriceUseCase.getPrice(priceQuery);
        return priceOptional.map(price -> ResponseEntity.ok(priceRSMapper.toPriceRS(price)))
                .orElseGet(() -> ResponseEntity.noContent().build());            
    }

}
