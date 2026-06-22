package com.inditex.pricesms.infrastructure.persistence.entity;

import java.io.Serializable;


import jakarta.persistence.Embeddable;
import lombok.Data;

@Embeddable
@Data
public class PriceId implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long brandId;
    private Long productId;
    private Long priceListId;
    private Integer priority;


}
