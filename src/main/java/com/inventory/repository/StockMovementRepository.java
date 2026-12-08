package com.inventory.repository;

import com.inventory.enums.MovementType;
import com.inventory.model.StockMovement;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

public interface StockMovementRepository {
    StockMovement save(StockMovement movement);

    Optional<StockMovement> findById(Long id);

    List<StockMovement> findAll();

    List<StockMovement> findByProductId(Long productId);

    List<StockMovement> findByMovementType(MovementType movementType);

    List<StockMovement> findByCreatedAtBetween(Instant from, Instant to);

    long count();


}
