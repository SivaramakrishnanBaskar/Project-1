package com.staynest.entity;
import com.staynest.enums.MenuCategory;
import jakarta.persistence.*;

@Entity
@Table(name = "MenuItem")
public class MenuItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "MenuItemID")
    private Integer menuItemId;

    @Column(name = "Name", nullable = false, length = 150)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "Category")
    private MenuCategory category;

    @Column(name = "Price")
    private Double price;

    @Column(name = "IsAvailable")
    private Boolean isAvailable;

    @Column(name = "DietaryTags", length = 200)
    private String dietaryTags;

    public MenuItem() {}

    public Integer getMenuItemId() { return this.menuItemId; }
    public void setMenuItemId(Integer menuItemId) { this.menuItemId = menuItemId; }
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
        private final MenuItem instance = new MenuItem();
        public Builder menuItemId(Integer menuItemId) { instance.menuItemId = menuItemId; return this; }
        public Builder name(String name) { instance.name = name; return this; }
        public Builder category(MenuCategory category) { instance.category = category; return this; }
        public Builder price(Double price) { instance.price = price; return this; }
        public Builder isAvailable(Boolean isAvailable) { instance.isAvailable = isAvailable; return this; }
        public Builder dietaryTags(String dietaryTags) { instance.dietaryTags = dietaryTags; return this; }
        public MenuItem build() { return instance; }
    }
}
