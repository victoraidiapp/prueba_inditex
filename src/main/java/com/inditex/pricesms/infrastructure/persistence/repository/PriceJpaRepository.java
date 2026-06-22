package com.inditex.pricesms.infrastructure.persistence.repository;

import java.time.LocalDateTime;
import java.util.List;


import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.inditex.pricesms.infrastructure.persistence.entity.PriceEntity;
import com.inditex.pricesms.infrastructure.persistence.entity.PriceId;

@Repository
public interface PriceJpaRepository extends JpaRepository<PriceEntity, PriceId> {

    @Query("SELECT p FROM PriceEntity p WHERE p.brandId = :brandId AND p.productId = :productId AND :queryDate BETWEEN p.startDate AND p.endDate ORDER BY p.priority DESC")
    List<PriceEntity> findPrice(@Param("brandId") Long brandId, @Param("productId") Long productId, @Param("queryDate") LocalDateTime queryDate, Pageable pageable);

}
