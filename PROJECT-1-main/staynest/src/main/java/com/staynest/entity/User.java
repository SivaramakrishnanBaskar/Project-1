package com.staynest.entity;

import com.staynest.enums.Role;
import com.staynest.enums.UserStatus;
import jakarta.persistence.*;

@Entity
@Table(name = "User")
public class User {
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "UserID")
    private Integer userId;

    @Column(name = "Name", nullable = false, length = 100)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "Role", nullable = false)
    private Role role;

    @Column(name = "Email", unique = true, nullable = false, length = 150)
    private String email;

    @Column(name = "Phone", length = 20)
    private String phone;

    @Column(name = "PropertyID")
    private Integer propertyId;

    @Enumerated(EnumType.STRING)
    @Column(name = "Status")
    private UserStatus status;

    @Column(name = "Password")
    private String password;

    public User() {}

    public Integer getUserId() { return this.userId; }
    public void setUserId(Integer userId) { this.userId = userId; }
    public String getName() { return this.name; }
    public void setName(String name) { this.name = name; }
    public Role getRole() { return this.role; }
    public void setRole(Role role) { this.role = role; }
    public String getEmail() { return this.email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return this.phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public Integer getPropertyId() { return this.propertyId; }
    public void setPropertyId(Integer propertyId) { this.propertyId = propertyId; }
    public UserStatus getStatus() { return this.status; }
    public void setStatus(UserStatus status) { this.status = status; }
    public String getPassword() { return this.password; }
    public void setPassword(String password) { this.password = password; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final User instance = new User();
        public Builder userId(Integer userId) { instance.userId = userId; return this; }
        public Builder name(String name) { instance.name = name; return this; }
        public Builder role(Role role) { instance.role = role; return this; }
        public Builder email(String email) { instance.email = email; return this; }
        public Builder phone(String phone) { instance.phone = phone; return this; }
        public Builder propertyId(Integer propertyId) { instance.propertyId = propertyId; return this; }
        public Builder status(UserStatus status) { instance.status = status; return this; }
        public Builder password(String password) { instance.password = password; return this; }
        public User build() { return instance; }
    }
}
