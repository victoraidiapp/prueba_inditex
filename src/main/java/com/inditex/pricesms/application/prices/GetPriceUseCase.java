package com.inditex.pricesms.application.prices;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.inditex.pricesms.domain.price.PriceRepository;
import com.inditex.pricesms.domain.price.dto.Price;
import com.inditex.pricesms.domain.price.dto.PriceQuery;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class GetPriceUseCase {

    private final PriceRepository priceRepository;

    public GetPriceUseCase(PriceRepository priceRepository) {
        this.priceRepository = priceRepository;
    }

    public Optional<Price> getPrice(PriceQuery priceQuery) {
        return priceRepository.findPrice(priceQuery);
    }


}
