package com.staynest.entity;

import com.staynest.enums.OrderStatus;
import com.staynest.enums.OrderType;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "FBOrder")
public class FBOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "OrderID")
    private Integer orderId;

    @Column(name = "StayID")
    private Integer stayId;

    @Column(name = "TableNumber", length = 20)
    private String tableNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "OrderType")
    private OrderType orderType;

    @Column(name = "ItemsJSON", columnDefinition = "TEXT")
    private String itemsJson;

    @Column(name = "TotalAmount")
    private Double totalAmount;

    @CreationTimestamp
    @Column(name = "OrderTime", updatable = false)
    private LocalDateTime orderTime;

    @Enumerated(EnumType.STRING)
    @Column(name = "Status")
    private OrderStatus status;

    public FBOrder() {}

    public Integer getOrderId() { return this.orderId; }
    public void setOrderId(Integer orderId) { this.orderId = orderId; }
    public Integer getStayId() { return this.stayId; }
    public void setStayId(Integer stayId) { this.stayId = stayId; }
    public String getTableNumber() { return this.tableNumber; }
    public void setTableNumber(String tableNumber) { this.tableNumber = tableNumber; }
    public OrderType getOrderType() { return this.orderType; }
    public void setOrderType(OrderType orderType) { this.orderType = orderType; }
    public String getItemsJson() { return this.itemsJson; }
    public void setItemsJson(String itemsJson) { this.itemsJson = itemsJson; }
    public Double getTotalAmount() { return this.totalAmount; }
    public void setTotalAmount(Double totalAmount) { this.totalAmount = totalAmount; }
    public LocalDateTime getOrderTime() { return this.orderTime; }
    public void setOrderTime(LocalDateTime orderTime) { this.orderTime = orderTime; }
    public OrderStatus getStatus() { return this.status; }
    public void setStatus(OrderStatus status) { this.status = status; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final FBOrder instance = new FBOrder();
        public Builder orderId(Integer orderId) { instance.orderId = orderId; return this; }
        public Builder stayId(Integer stayId) { instance.stayId = stayId; return this; }
        public Builder tableNumber(String tableNumber) { instance.tableNumber = tableNumber; return this; }
        public Builder orderType(OrderType orderType) { instance.orderType = orderType; return this; }
        public Builder itemsJson(String itemsJson) { instance.itemsJson = itemsJson; return this; }
        public Builder totalAmount(Double totalAmount) { instance.totalAmount = totalAmount; return this; }
        public Builder orderTime(LocalDateTime orderTime) { instance.orderTime = orderTime; return this; }
        public Builder status(OrderStatus status) { instance.status = status; return this; }
        public FBOrder build() { return instance; }
    }
}
