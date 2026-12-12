package com.bulkflow.supply.platform.eb7747u20231f412.supply.domain.model.aggregates;

import com.bulkflow.supply.platform.eb7747u20231f412.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.bulkflow.supply.platform.eb7747u20231f412.supply.application.commands.CreateDispatchOrderCommand;
import com.bulkflow.supply.platform.eb7747u20231f412.supply.domain.model.valueobjects.DispatchStatus;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class DispatchOrder extends AbstractDomainAggregateRoot<DispatchOrder> {
    private Long id;
    private Long siloId;
    private String productionLineCode;
    private MaterialSilo requestedQuantity;
    private DispatchStatus dispatchStatus;
    private LocalDateTime requestedAt;

    public DispatchOrder(CreateDispatchOrderCommand command, Long id) {
        if(command == null){ throw new IllegalArgumentException("Command cannot be null");}

        this.id = null;
        this.siloId = command.siloId();
        this.productionLineCode = command.productionLineCode();
        this.requestedQuantity = command.requestedQuantity();
        this.dispatchStatus = DispatchStatus.PENDING;
        this.requestedAt = command.requestedAt();
    }

    public DispatchOrder(Long id, Long siloId, String productionLineCode, MaterialSilo requestedQuantity,DispatchStatus dispatchStatus,LocalDateTime requestedAt) {
        this.id = id;
        this.siloId = siloId;
        this.productionLineCode = productionLineCode;
        this.requestedQuantity = requestedQuantity;
        this.dispatchStatus = dispatchStatus;
        this.requestedAt = requestedAt;
    }


}
