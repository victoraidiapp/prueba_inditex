package com.inditex.pricesms.application.prices;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.inditex.pricesms.domain.price.PriceRepository;
import com.inditex.pricesms.domain.price.dto.Price;
import com.inditex.pricesms.domain.price.dto.PriceQuery;

@ExtendWith(MockitoExtension.class)
class GetPriceUseCaseTest {

    @Mock
    private PriceRepository priceRepository;

    @InjectMocks
    private GetPriceUseCase getPriceUseCase;

    @Test
    void testGetPriceWhenPriceExists() {
        // Given
        LocalDateTime queryDate = LocalDateTime.of(2026, 6, 15, 10, 0);
        PriceQuery priceQuery = PriceQuery.builder()
                .brandId(1L)
                .productId(100L)
                .queryDate(queryDate)
                .build();

        Price expectedPrice = Price.builder()
                .brandId(1L)
                .productId(100L)
                .priceListId(1L)
                .startDate(LocalDateTime.of(2026, 6, 15, 0, 0))
                .endDate(LocalDateTime.of(2026, 6, 15, 23, 59))
                .priority(1)
                .price(new BigDecimal("29.99"))
                .currency("EUR")
                .build();

        when(priceRepository.findPrice(priceQuery)).thenReturn(Optional.of(expectedPrice));

        // When
        Optional<Price> result = getPriceUseCase.getPrice(priceQuery);

        // Then
        assertTrue(result.isPresent());
        assertEquals(expectedPrice.getBrandId(), result.get().getBrandId());
        assertEquals(expectedPrice.getProductId(), result.get().getProductId());
        assertEquals(new BigDecimal("29.99"), result.get().getPrice());
        verify(priceRepository, times(1)).findPrice(priceQuery);
    }

    @Test
    void testGetPriceWhenPriceDoesNotExist() {
        // Given
        LocalDateTime queryDate = LocalDateTime.of(2026, 6, 15, 10, 0);
        PriceQuery priceQuery = PriceQuery.builder()
                .brandId(999L)
                .productId(999L)
                .queryDate(queryDate)
                .build();

        when(priceRepository.findPrice(priceQuery)).thenReturn(Optional.empty());

        // When
        Optional<Price> result = getPriceUseCase.getPrice(priceQuery);

        // Then
        assertFalse(result.isPresent());
        verify(priceRepository, times(1)).findPrice(priceQuery);
    }
}
