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

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "rental_order_lines")
@Getter
@Setter
@NoArgsConstructor
public class RentalOrderLine {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "order_id", nullable = false)
    private RentalOrder order;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_line_id")
    private RentalOrderLine parentLine;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "item_model_id", nullable = false)
    private ItemModel itemModel;

    @Column(name = "line_type", nullable = false, length = 30)
    private String lineType;

    @Column(nullable = false, length = 20)
    private String source = "MANUAL";

    @Column(nullable = false)
    private Integer quantity = 1;

    @Column(name = "rate_plan_id")
    private UUID ratePlanId;

    /*
     * The database also checks item_model_id through a composite FK.
     * JPA joins the object through rate_plan_id; the database constraint
     * remains the final consistency guard.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "rate_plan_id", insertable = false, updatable = false)
    private RentalRatePlan ratePlan;

    @Column(name = "model_name_snapshot", nullable = false, length = 200)
    private String modelNameSnapshot;

    @Column(name = "plan_name_snapshot", length = 100)
    private String planNameSnapshot;

    @Column(name = "duration_hours_snapshot")
    private Integer durationHoursSnapshot;

    @Column(name = "unit_price_vnd", nullable = false)
    private Long unitPriceVnd = 0L;

    @Column(name = "overtime_rate_vnd", nullable = false)
    private Long overtimeRateVnd = 0L;

    @Column(name = "deposit_unit_vnd", nullable = false)
    private Long depositUnitVnd = 0L;

    @Column(name = "rental_from", nullable = false)
    private OffsetDateTime rentalFrom;

    @Column(name = "rental_to", nullable = false)
    private OffsetDateTime rentalTo;

    @Column(name = "line_total_vnd", nullable = false)
    private Long lineTotalVnd = 0L;

    @Column(columnDefinition = "text")
    private String note;

    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt;
}
