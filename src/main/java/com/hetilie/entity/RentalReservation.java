package com.hetilie.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "rental_reservations")
@Getter
@Setter
@NoArgsConstructor
public class RentalReservation {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "order_line_id", nullable = false, insertable = false, updatable = false)
    private RentalOrderLine orderLine;

    @Column(name = "order_line_id", nullable = false)
    private UUID orderLineId;

    @Column(name = "item_model_id", nullable = false)
    private UUID itemModelId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "inventory_unit_id", nullable = false, insertable = false, updatable = false)
    private InventoryUnit inventoryUnit;

    @Column(name = "inventory_unit_id", nullable = false)
    private UUID inventoryUnitId;

    @Column(name = "reserved_from", nullable = false)
    private OffsetDateTime reservedFrom;

    @Column(name = "reserved_to", nullable = false)
    private OffsetDateTime reservedTo;

    /*
     * PostgreSQL generated tstzrange used by the no-overlap exclusion constraint.
     */
    @JdbcTypeCode(SqlTypes.OTHER)
    @Column(name = "reserved_period", insertable = false, updatable = false)
    private String reservedPeriod;

    @Column(nullable = false, length = 20)
    private String status = "HELD";

    @Column(name = "actual_out_at")
    private OffsetDateTime actualOutAt;

    @Column(name = "actual_return_at")
    private OffsetDateTime actualReturnAt;

    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt;
}
