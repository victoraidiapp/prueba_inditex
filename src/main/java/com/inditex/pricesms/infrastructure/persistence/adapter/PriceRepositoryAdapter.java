package com.inditex.pricesms.infrastructure.persistence.adapter;

import java.util.Optional;

import java.util.List;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;

import com.inditex.pricesms.domain.price.PriceRepository;
import com.inditex.pricesms.domain.price.dto.Price;
import com.inditex.pricesms.domain.price.dto.PriceQuery;
import com.inditex.pricesms.infrastructure.persistence.mapper.PriceMapper;
import com.inditex.pricesms.infrastructure.persistence.repository.PriceJpaRepository;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class PriceRepositoryAdapter implements PriceRepository {

    private final PriceMapper priceMapper;
    private final PriceJpaRepository priceEntityRepository;

    public PriceRepositoryAdapter(PriceMapper priceMapper, PriceJpaRepository priceEntityRepository) {
        this.priceMapper = priceMapper;
        this.priceEntityRepository = priceEntityRepository;
    }

    @Override
    public Optional<Price> findPrice(PriceQuery priceQuery) {
    return priceEntityRepository
        .findPrice(priceQuery.getBrandId(), priceQuery.getProductId(), 
                   priceQuery.getQueryDate(), PageRequest.of(0, 1))
        .stream()
        .findFirst()  // Toma solo el primero
        .map(priceMapper::toDomainPrice);
    }

}
