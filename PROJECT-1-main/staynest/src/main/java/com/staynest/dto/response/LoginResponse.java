package com.staynest.dto.response;


public class LoginResponse {
    private String token;
    private String role;
    private Integer userId;

    public LoginResponse() {}

    public String getToken() { return this.token; }
    public void setToken(String token) { this.token = token; }
    public String getRole() { return this.role; }
    public void setRole(String role) { this.role = role; }
    public Integer getUserId() { return this.userId; }
    public void setUserId(Integer userId) { this.userId = userId; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final LoginResponse instance = new LoginResponse();
        public Builder token(String token) { instance.token = token; return this; }
        public Builder role(String role) { instance.role = role; return this; }
        public Builder userId(Integer userId) { instance.userId = userId; return this; }
        public LoginResponse build() { return instance; }
    }
}
