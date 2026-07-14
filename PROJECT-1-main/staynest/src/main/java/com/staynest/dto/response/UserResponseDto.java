package com.staynest.dto.response;

import com.staynest.enums.Role;
import com.staynest.enums.UserStatus;

public class UserResponseDto {
    private Integer userId;
    private String name;
    private Role role;
    private String email;
    private String phone;
    private Integer propertyId;
    private UserStatus status;

    public UserResponseDto() {}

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

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final UserResponseDto instance = new UserResponseDto();
        public Builder userId(Integer userId) { instance.userId = userId; return this; }
        public Builder name(String name) { instance.name = name; return this; }
        public Builder role(Role role) { instance.role = role; return this; }
        public Builder email(String email) { instance.email = email; return this; }
        public Builder phone(String phone) { instance.phone = phone; return this; }
        public Builder propertyId(Integer propertyId) { instance.propertyId = propertyId; return this; }
        public Builder status(UserStatus status) { instance.status = status; return this; }
        public UserResponseDto build() { return instance; }
    }
}
