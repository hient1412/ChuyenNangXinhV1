package com.hetilie.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "kit_components")
@Getter
@Setter
@NoArgsConstructor
public class KitComponent {

    @EmbeddedId
    private KitComponentId id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("parentModelId")
    @JoinColumn(name = "parent_model_id", nullable = false)
    private ItemModel parentModel;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("componentModelId")
    @JoinColumn(name = "component_model_id", nullable = false)
    private ItemModel componentModel;

    @Column(nullable = false)
    private Integer quantity;

    @Column(name = "is_required", nullable = false)
    private boolean required = true;

    @Column(name = "is_included", nullable = false)
    private boolean included = true;

    @Column(columnDefinition = "text")
    private String note;
}
