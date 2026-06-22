package com.inditex.pricesms.infrastructure.persistence.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import com.inditex.pricesms.domain.price.dto.Price;
import com.inditex.pricesms.infrastructure.persistence.entity.PriceEntity;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING
)
public interface PriceMapper {

    Price toDomainPrice(PriceEntity priceEntity);
}