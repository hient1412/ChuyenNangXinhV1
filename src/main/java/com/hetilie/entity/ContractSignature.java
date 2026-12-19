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
@Table(name = "contract_signatures")
@Getter
@Setter
@NoArgsConstructor
public class ContractSignature {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "contract_id", nullable = false)
    private RentalContract contract;

    @Column(name = "signer_role", nullable = false, length = 20)
    private String signerRole;

    @Column(name = "signer_name_snapshot", nullable = false, length = 150)
    private String signerNameSnapshot;

    @Column(name = "signature_method", nullable = false, length = 30)
    private String signatureMethod;

    @Column(name = "signature_data", columnDefinition = "text")
    private String signatureData;

    @Column(name = "signed_at", nullable = false)
    private OffsetDateTime signedAt;
}
