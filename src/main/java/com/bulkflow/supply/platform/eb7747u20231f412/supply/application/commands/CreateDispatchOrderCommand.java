package com.bulkflow.supply.platform.eb7747u20231f412.supply.application.commands;

import com.bulkflow.supply.platform.eb7747u20231f412.supply.domain.model.aggregates.MaterialSilo;

import java.time.LocalDateTime;

public record CreateDispatchOrderCommand(
        Long siloId,
        String productionLineCode,
        MaterialSilo requestedQuantity,
        LocalDateTime requestedAt
) {
}
