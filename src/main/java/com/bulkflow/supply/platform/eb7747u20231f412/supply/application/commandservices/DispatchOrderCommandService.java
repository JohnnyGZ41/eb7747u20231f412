package com.bulkflow.supply.platform.eb7747u20231f412.supply.application.commandservices;

import com.bulkflow.supply.platform.eb7747u20231f412.shared.application.result.ApplicationError;
import com.bulkflow.supply.platform.eb7747u20231f412.shared.application.result.Result;
import com.bulkflow.supply.platform.eb7747u20231f412.supply.domain.model.aggregates.DispatchOrder;
import com.bulkflow.supply.platform.eb7747u20231f412.supply.application.commands.CreateDispatchOrderCommand;

public interface DispatchOrderCommandService {
    Result<DispatchOrder, ApplicationError> handle(CreateDispatchOrderCommand command);
}
