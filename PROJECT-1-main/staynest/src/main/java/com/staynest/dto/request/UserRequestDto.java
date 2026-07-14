package com.staynest.dto.request;

import com.staynest.enums.Role;

public class UserRequestDto {
    private String name;
    private Role role;
    private String email;
    private String phone;
    private Integer propertyId;
    private String password;

    public UserRequestDto() {}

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
    public String getPassword() { return this.password; }
    public void setPassword(String password) { this.password = password; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final UserRequestDto instance = new UserRequestDto();
        public Builder name(String name) { instance.name = name; return this; }
        public Builder role(Role role) { instance.role = role; return this; }
        public Builder email(String email) { instance.email = email; return this; }
        public Builder phone(String phone) { instance.phone = phone; return this; }
        public Builder propertyId(Integer propertyId) { instance.propertyId = propertyId; return this; }
        public Builder password(String password) { instance.password = password; return this; }
        public UserRequestDto build() { return instance; }
    }
}
