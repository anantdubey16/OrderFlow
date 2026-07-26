package com.orderflow.order.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.math.BigDecimal;

/**
 * Order line item entity.
 */
@Entity
@Table(name = "order_items")
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    @Column(nullable = false)
    private Long productId;

    @Column(nullable = false)
    private int quantity;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal unitPrice;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal totalPrice;

    /**
     * Creates an empty JPA entity.
     */
    protected OrderItem() {
    }

    /**
     * Creates a new order item and calculates its total price.
     *
     * @param productId product identifier
     * @param quantity item quantity
     * @param unitPrice unit price
     */
    public OrderItem(Long productId, int quantity, BigDecimal unitPrice) {
        this.productId = productId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.totalPrice = unitPrice.multiply(BigDecimal.valueOf(quantity));
    }

    /**
     * Returns the item identifier.
     *
     * @return identifier
     */
    public Long getId() {
        return id;
    }

    /**
     * Links the item to its parent order.
     *
     * @param order parent order
     */
    public void setOrder(Order order) {
        this.order = order;
    }

    /**
     * Returns the product identifier.
     *
     * @return product id
     */
    public Long getProductId() {
        return productId;
    }

    /**
     * Returns the quantity.
     *
     * @return quantity
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Returns the unit price.
     *
     * @return unit price
     */
    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    /**
     * Returns the line total.
     *
     * @return total price
     */
    public BigDecimal getTotalPrice() {
        return totalPrice;
    }
}
