package com.bulkflow.supply.platform.eb7747u20231f412.supply.infrastructure.persistence.JPA.repositories;

import com.bulkflow.supply.platform.eb7747u20231f412.supply.domain.model.aggregates.DispatchOrder;

public interface DispatchOrderRepository {
    DispatchOrder save(DispatchOrder dispatchOrder);
}
