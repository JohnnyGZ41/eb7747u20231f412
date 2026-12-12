package com.bulkflow.supply.platform.eb7747u20231f412.supply.domain.model.aggregates;

import com.bulkflow.supply.platform.eb7747u20231f412.supply.domain.model.valueobjects.MaterialQuantity;
import lombok.Getter;
import com.bulkflow.supply.platform.eb7747u20231f412.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.bulkflow.supply.platform.eb7747u20231f412.supply.domain.model.valueobjects.siloStatus;

import java.math.BigDecimal;

@Getter
public class MaterialSilo extends AbstractDomainAggregateRoot<MaterialSilo> {
    private Long id;
    private String siloCode;
    private String locationCode;
    private MaterialQuantity availableQuantity;
    private Long activeOrderID;

    public MaterialSilo(long id, String siloCode, String locationCode, MaterialQuantity availableQuantity, long activeOrderID) {
        this.id = id;
        this.siloCode = siloCode;
        this.locationCode = locationCode;
        this.availableQuantity = availableQuantity;
        this.activeOrderID = null;

    }
    public siloStatus getSiloStatus(){
       boolean available = availableQuantity.amount().compareTo(BigDecimal.ZERO) > 0;
       return (available && activeOrderID == null) ? siloStatus.AVAILABLE : siloStatus.UNAVAILABLE;
    }
    public boolean isEligibleForDispatch(){
        return getSiloStatus() == siloStatus.AVAILABLE;
    }
}
