package com.bulkflow.supply.platform.eb7747u20231f412.supply.domain.model.events;

import com.bulkflow.supply.platform.eb7747u20231f412.supply.domain.model.aggregates.MaterialSilo;

import java.time.LocalDateTime;

public record DispatchOrderCreatedEvent(
        Long id,
        Long siloId,
        String productionLineCode,
        MaterialSilo requestedQuantity,
        LocalDateTime requestedAt
) {
}
