package com.inditex.pricesms.infrastructure.persistence.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import lombok.Data;




@Entity
@Table(name = "PRICES")
@IdClass(PriceId.class)
@Data
public class PriceEntity {

    @Column(name = "BRAND_ID", nullable = false)
    @Id
    private Long brandId;
    @Column(name = "PRODUCT_ID", nullable = false)
    @Id
    private Long productId;
    @Column(name = "PRICE_LIST", nullable = false)
    @Id
    private Long priceListId;
    @Column(name = "START_DATE", nullable = false)
    private LocalDateTime startDate;
    @Column(name = "END_DATE", nullable = false)    
    private LocalDateTime endDate;
    @Column(name = "PRIORITY", nullable = false)
    @Id
    private Integer priority;
    @Column(name = "PRICE", nullable = false)
    private BigDecimal price;
    @Column(name = "CURR", nullable = false, length = 3)
    private String currency;

}
