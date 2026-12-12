package com.bulkflow.supply.platform.eb7747u20231f412.supply.infrastructure.persistence.JPA.entities;

import com.bulkflow.supply.platform.eb7747u20231f412.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;

@Getter
@Entity
@Table(name = "dispatch_order")
public class DispatchOrderEntity extends AuditableAbstractPersistenceEntity {

    @Column(nullable=false)
    private String siloId;
}
