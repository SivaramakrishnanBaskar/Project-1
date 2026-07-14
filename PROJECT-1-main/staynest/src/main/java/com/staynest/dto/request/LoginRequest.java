package com.staynest.dto.request;


public class LoginRequest {
    private String email;
    private String password;

    public LoginRequest() {}

    public String getEmail() { return this.email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return this.password; }
    public void setPassword(String password) { this.password = password; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final LoginRequest instance = new LoginRequest();
        public Builder email(String email) { instance.email = email; return this; }
        public Builder password(String password) { instance.password = password; return this; }
        public LoginRequest build() { return instance; }
    }
}
