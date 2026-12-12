package com.bulkflow.supply.platform.eb7747u20231f412.supply.infrastructure.persistence.JPA.entities;

import com.bulkflow.supply.platform.eb7747u20231f412.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@Entity
@Table(name = "material_silo")
public class MaterialSiloEntity extends AuditableAbstractPersistenceEntity {
    @Column(nullable=false, unique=true)
    private String siloCode;

    @Column(nullable = false)
    private String locationCode;

    @Column(name = "available_quantity_amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal availableQuantityAmount;

}
