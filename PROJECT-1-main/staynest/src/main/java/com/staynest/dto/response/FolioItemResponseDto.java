package com.staynest.dto.response;

import com.staynest.enums.ChargeType;
import java.time.LocalDateTime;

public class FolioItemResponseDto {
    private Integer folioItemId;
    private Integer stayId;
    private ChargeType chargeType;
    private String description;
    private Double amount;
    private LocalDateTime postedDate;
    private Integer postedBy;

    public FolioItemResponseDto() {}

    public Integer getFolioItemId() { return this.folioItemId; }
    public void setFolioItemId(Integer folioItemId) { this.folioItemId = folioItemId; }
    public Integer getStayId() { return this.stayId; }
    public void setStayId(Integer stayId) { this.stayId = stayId; }
    public ChargeType getChargeType() { return this.chargeType; }
    public void setChargeType(ChargeType chargeType) { this.chargeType = chargeType; }
    public String getDescription() { return this.description; }
    public void setDescription(String description) { this.description = description; }
    public Double getAmount() { return this.amount; }
    public void setAmount(Double amount) { this.amount = amount; }
    public LocalDateTime getPostedDate() { return this.postedDate; }
    public void setPostedDate(LocalDateTime postedDate) { this.postedDate = postedDate; }
    public Integer getPostedBy() { return this.postedBy; }
    public void setPostedBy(Integer postedBy) { this.postedBy = postedBy; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final FolioItemResponseDto instance = new FolioItemResponseDto();
        public Builder folioItemId(Integer folioItemId) { instance.folioItemId = folioItemId; return this; }
        public Builder stayId(Integer stayId) { instance.stayId = stayId; return this; }
        public Builder chargeType(ChargeType chargeType) { instance.chargeType = chargeType; return this; }
        public Builder description(String description) { instance.description = description; return this; }
        public Builder amount(Double amount) { instance.amount = amount; return this; }
        public Builder postedDate(LocalDateTime postedDate) { instance.postedDate = postedDate; return this; }
        public Builder postedBy(Integer postedBy) { instance.postedBy = postedBy; return this; }
        public FolioItemResponseDto build() { return instance; }
    }
}
