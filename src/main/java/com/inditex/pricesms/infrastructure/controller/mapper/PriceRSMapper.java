package com.inditex.pricesms.infrastructure.controller.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import com.inditex.pricesms.domain.price.dto.Price;
import com.inditex.pricesms.infrastructure.controller.dto.PriceRS;


@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface PriceRSMapper {
    PriceRS toPriceRS(Price price);

}
