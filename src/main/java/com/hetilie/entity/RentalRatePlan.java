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

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "rental_rate_plans")
@Getter
@Setter
@NoArgsConstructor
public class RentalRatePlan {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "item_model_id", nullable = false)
    private ItemModel itemModel;

    @Column(nullable = false, length = 30)
    private String code;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(name = "duration_hours", nullable = false)
    private Integer durationHours;

    @Column(name = "price_vnd", nullable = false)
    private Long priceVnd;

    @Column(name = "overtime_rate_vnd", nullable = false)
    private Long overtimeRateVnd = 0L;

    @Column(name = "grace_minutes", nullable = false)
    private Integer graceMinutes = 0;

    @Column(name = "deposit_vnd", nullable = false)
    private Long depositVnd = 0L;

    @Column(name = "valid_from", nullable = false)
    private LocalDate validFrom;

    @Column(name = "valid_to")
    private LocalDate validTo;

    @Column(name = "is_active", nullable = false)
    private boolean active = true;

    /*
     * PostgreSQL generated daterange used by rental_rate_plans_no_overlap.
     * It is read-only from JPA; the database remains responsible for its value.
     */
    @JdbcTypeCode(SqlTypes.OTHER)
    @Column(name = "valid_period", insertable = false, updatable = false)
    private String validPeriod;

    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;
}
