package com.inditex.pricesms.infrastructure;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.inditex.pricesms.application.prices.GetPriceUseCase;
import com.inditex.pricesms.domain.price.dto.Price;
import com.inditex.pricesms.domain.price.dto.PriceQuery;
import com.inditex.pricesms.infrastructure.controller.PriceController;
import com.inditex.pricesms.infrastructure.controller.dto.PriceRS;
import com.inditex.pricesms.infrastructure.controller.mapper.PriceRSMapper;

@ExtendWith(MockitoExtension.class)
class PriceControllerTest {

    @Mock
    private GetPriceUseCase getPriceUseCase;

    @Mock
    private PriceRSMapper priceRSMapper;

    @InjectMocks
    private PriceController priceController;

    @Test
    void testGetPriceWhenPriceIsFound() {
        // Given
        Long brandId = 1L;
        Long productId = 100L;
        String queryDate = "2026-06-15 10:00";

        Price price = Price.builder()
                .brandId(brandId)
                .productId(productId)
                .priceListId(1L)
                .startDate(LocalDateTime.of(2026, 6, 15, 0, 0))
                .endDate(LocalDateTime.of(2026, 6, 15, 23, 59))
                .priority(1)
                .price(new BigDecimal("29.99"))
                .currency("EUR")
                .build();

        PriceRS priceRS = PriceRS.builder()
                .brandId(brandId)
                .productId(productId)
                .priceListId(1L)
                .startDate(LocalDateTime.of(2026, 6, 15, 0, 0))
                .endDate(LocalDateTime.of(2026, 6, 15, 23, 59))
                .priority(1)
                .price(new BigDecimal("29.99"))
                .currency("EUR")
                .build();

        PriceQuery priceQuery = PriceQuery.builder()
                .brandId(brandId)
                .productId(productId)
                .queryDate(LocalDateTime.parse(queryDate, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")))
                .build();

        when(getPriceUseCase.getPrice(priceQuery)).thenReturn(Optional.of(price));
        when(priceRSMapper.toPriceRS(price)).thenReturn(priceRS);

        // When
        ResponseEntity<PriceRS> response = priceController.getPrice(brandId, productId, queryDate);

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(priceRS, response.getBody());
        verify(getPriceUseCase, times(1)).getPrice(priceQuery);
        verify(priceRSMapper, times(1)).toPriceRS(price);
    }

    @Test
    void testGetPriceWhenPriceIsNotFound() {
        // Given
        Long brandId = 999L;
        Long productId = 999L;
        String queryDate = "2026-06-15 10:00";

        PriceQuery priceQuery = PriceQuery.builder()
                .brandId(brandId)
                .productId(productId)
                .queryDate(LocalDateTime.parse(queryDate, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")))
                .build();

        when(getPriceUseCase.getPrice(priceQuery))
                .thenReturn(Optional.empty());

        // When
        ResponseEntity<PriceRS> response = priceController.getPrice(brandId, productId, queryDate);

        // Then
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(getPriceUseCase, times(1)).getPrice(priceQuery);
    }
}
