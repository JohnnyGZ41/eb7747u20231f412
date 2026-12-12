package com.bulkflow.supply.platform.eb7747u20231f412.supply.domain.model.valueobjects;

import java.math.BigDecimal;

public record MaterialQuantity(BigDecimal amount, MaterialUnit unit) {

    public MaterialQuantity(BigDecimal amount, MaterialUnit unit) {
        if (amount == null || unit == null) {
            throw new IllegalArgumentException("quantity.required");
        }
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("quantity.nonNegative");
        }
        BigDecimal normalized = amount.stripTrailingZeros();
        int realScale =  Math.max(normalized.scale(), 0);
        int intDigits = normalized.precision() - normalized.scale();
        if(realScale>2 || intDigits>13) {
            throw new IllegalArgumentException("quantity.invalid");
        }

    }
}
