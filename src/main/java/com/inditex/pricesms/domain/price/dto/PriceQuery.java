package com.inditex.pricesms.domain.price.dto;

import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PriceQuery {

    private Long brandId;
    private Long productId;
    private LocalDateTime queryDate;
}
