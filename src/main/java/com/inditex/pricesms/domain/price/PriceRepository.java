package com.inditex.pricesms.domain.price;

import java.util.Optional;

import com.inditex.pricesms.domain.price.dto.Price;
import com.inditex.pricesms.domain.price.dto.PriceQuery;

public interface PriceRepository {

    Optional<Price> findPrice(PriceQuery priceQuery);

}
