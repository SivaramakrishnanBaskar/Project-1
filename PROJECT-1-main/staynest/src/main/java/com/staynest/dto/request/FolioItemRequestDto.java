package com.staynest.dto.request;

import com.staynest.enums.ChargeType;

public class FolioItemRequestDto {
    private ChargeType chargeType;
    private String description;
    private Double amount;
    private Integer postedBy;

    public FolioItemRequestDto() {}

    public ChargeType getChargeType() { return this.chargeType; }
    public void setChargeType(ChargeType chargeType) { this.chargeType = chargeType; }
    public String getDescription() { return this.description; }
    public void setDescription(String description) { this.description = description; }
    public Double getAmount() { return this.amount; }
    public void setAmount(Double amount) { this.amount = amount; }
    public Integer getPostedBy() { return this.postedBy; }
    public void setPostedBy(Integer postedBy) { this.postedBy = postedBy; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final FolioItemRequestDto instance = new FolioItemRequestDto();
        public Builder chargeType(ChargeType chargeType) { instance.chargeType = chargeType; return this; }
        public Builder description(String description) { instance.description = description; return this; }
        public Builder amount(Double amount) { instance.amount = amount; return this; }
        public Builder postedBy(Integer postedBy) { instance.postedBy = postedBy; return this; }
        public FolioItemRequestDto build() { return instance; }
    }
}
