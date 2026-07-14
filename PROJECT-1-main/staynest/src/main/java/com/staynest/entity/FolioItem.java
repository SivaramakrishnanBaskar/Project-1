package com.staynest.entity;

import com.staynest.enums.ChargeType;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "FolioItem")
public class FolioItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "FolioItemID")
    private Integer folioItemId;

    @ManyToOne
    @JoinColumn(name = "StayID")
    private StayRecord stayRecord;

    @Enumerated(EnumType.STRING)
    @Column(name = "ChargeType")
    private ChargeType chargeType;

    @Column(name = "Description", length = 200)
    private String description;

    @Column(name = "Amount")
    private Double amount;

    @CreationTimestamp
    @Column(name = "PostedDate", updatable = false)
    private LocalDateTime postedDate;

    @Column(name = "PostedBy")
    private Integer postedBy;

    public FolioItem() {}

    public Integer getFolioItemId() { return this.folioItemId; }
    public void setFolioItemId(Integer folioItemId) { this.folioItemId = folioItemId; }
    public StayRecord getStayRecord() { return this.stayRecord; }
    public void setStayRecord(StayRecord stayRecord) { this.stayRecord = stayRecord; }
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
        private final FolioItem instance = new FolioItem();
        public Builder folioItemId(Integer folioItemId) { instance.folioItemId = folioItemId; return this; }
        public Builder stayRecord(StayRecord stayRecord) { instance.stayRecord = stayRecord; return this; }
        public Builder chargeType(ChargeType chargeType) { instance.chargeType = chargeType; return this; }
        public Builder description(String description) { instance.description = description; return this; }
        public Builder amount(Double amount) { instance.amount = amount; return this; }
        public Builder postedDate(LocalDateTime postedDate) { instance.postedDate = postedDate; return this; }
        public Builder postedBy(Integer postedBy) { instance.postedBy = postedBy; return this; }
        public FolioItem build() { return instance; }
    }
}
