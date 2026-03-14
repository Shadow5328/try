package com.coreinventory.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "delivery_items")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class DeliveryItem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false)
    @JoinColumn(name = "delivery_id")
    private DeliveryOrder deliveryOrder;
    @ManyToOne(optional = false)
    @JoinColumn(name = "product_id")
    private Product product;
    private Integer quantity;
    @ManyToOne(optional = false)
    @JoinColumn(name = "warehouse_id")
    private Warehouse warehouse;
}
