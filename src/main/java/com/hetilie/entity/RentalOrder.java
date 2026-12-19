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
@Table(name = "rental_orders")
@Getter
@Setter
@NoArgsConstructor
public class RentalOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "order_no", nullable = false, unique = true, length = 50)
    private String orderNo;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @Column(nullable = false, length = 30)
    private String status = "DRAFT";

    @Column(name = "planned_from", nullable = false)
    private OffsetDateTime plannedFrom;

    @Column(name = "planned_to", nullable = false)
    private OffsetDateTime plannedTo;

    @Column(name = "actual_pickup_at")
    private OffsetDateTime actualPickupAt;

    @Column(name = "actual_return_at")
    private OffsetDateTime actualReturnAt;

    @Column(name = "subtotal_vnd", nullable = false)
    private Long subtotalVnd = 0L;

    @Column(name = "discount_vnd", nullable = false)
    private Long discountVnd = 0L;

    @Column(name = "surcharge_vnd", nullable = false)
    private Long surchargeVnd = 0L;

    @Column(name = "total_vnd", nullable = false)
    private Long totalVnd = 0L;

    @Column(name = "deposit_required_vnd", nullable = false)
    private Long depositRequiredVnd = 0L;

    @Column(name = "customer_name_snapshot", nullable = false, length = 150)
    private String customerNameSnapshot;

    @Column(name = "customer_phone_snapshot", nullable = false, length = 30)
    private String customerPhoneSnapshot;

    @Column(name = "customer_identity_snapshot", length = 50)
    private String customerIdentitySnapshot;

    @Column(columnDefinition = "text")
    private String note;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by")
    private User createdBy;

    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;
}
