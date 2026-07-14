package com.staynest.dto.request;

import com.staynest.enums.OrderType;

public class FBOrderRequestDto {
    private Integer stayId;
    private String tableNumber;
    private OrderType orderType;
    private String itemsJson;

    public FBOrderRequestDto() {}

    public Integer getStayId() { return this.stayId; }
    public void setStayId(Integer stayId) { this.stayId = stayId; }
    public String getTableNumber() { return this.tableNumber; }
    public void setTableNumber(String tableNumber) { this.tableNumber = tableNumber; }
    public OrderType getOrderType() { return this.orderType; }
    public void setOrderType(OrderType orderType) { this.orderType = orderType; }
    public String getItemsJson() { return this.itemsJson; }
    public void setItemsJson(String itemsJson) { this.itemsJson = itemsJson; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final FBOrderRequestDto instance = new FBOrderRequestDto();
        public Builder stayId(Integer stayId) { instance.stayId = stayId; return this; }
        public Builder tableNumber(String tableNumber) { instance.tableNumber = tableNumber; return this; }
        public Builder orderType(OrderType orderType) { instance.orderType = orderType; return this; }
        public Builder itemsJson(String itemsJson) { instance.itemsJson = itemsJson; return this; }
        public FBOrderRequestDto build() { return instance; }
    }
}
