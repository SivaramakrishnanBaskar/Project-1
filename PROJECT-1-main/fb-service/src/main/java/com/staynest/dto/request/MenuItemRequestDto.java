package com.staynest.dto.request;

import com.staynest.enums.MenuCategory;

public class MenuItemRequestDto {
    private String name;
    private MenuCategory category;
    private Double price;
    private Boolean isAvailable;
    private String dietaryTags;

    public MenuItemRequestDto() {}

    public String getName() { return this.name; }
    public void setName(String name) { this.name = name; }
    public MenuCategory getCategory() { return this.category; }
    public void setCategory(MenuCategory category) { this.category = category; }
    public Double getPrice() { return this.price; }
    public void setPrice(Double price) { this.price = price; }
    public Boolean getIsAvailable() { return this.isAvailable; }
    public void setIsAvailable(Boolean isAvailable) { this.isAvailable = isAvailable; }
    public String getDietaryTags() { return this.dietaryTags; }
    public void setDietaryTags(String dietaryTags) { this.dietaryTags = dietaryTags; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final MenuItemRequestDto instance = new MenuItemRequestDto();
        public Builder name(String name) { instance.name = name; return this; }
        public Builder category(MenuCategory category) { instance.category = category; return this; }
        public Builder price(Double price) { instance.price = price; return this; }
        public Builder isAvailable(Boolean isAvailable) { instance.isAvailable = isAvailable; return this; }
        public Builder dietaryTags(String dietaryTags) { instance.dietaryTags = dietaryTags; return this; }
        public MenuItemRequestDto build() { return instance; }
    }
}
