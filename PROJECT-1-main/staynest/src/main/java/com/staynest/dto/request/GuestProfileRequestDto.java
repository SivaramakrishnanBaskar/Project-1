package com.staynest.dto.request;


public class GuestProfileRequestDto {
    private String name;
    private String email;
    private String phone;
    private String nationality;
    private String idDocumentType;
    private String idNumber;
    private String preferencesJson;

    public GuestProfileRequestDto() {}

    public String getName() { return this.name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return this.email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return this.phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getNationality() { return this.nationality; }
    public void setNationality(String nationality) { this.nationality = nationality; }
    public String getIdDocumentType() { return this.idDocumentType; }
    public void setIdDocumentType(String idDocumentType) { this.idDocumentType = idDocumentType; }
    public String getIdNumber() { return this.idNumber; }
    public void setIdNumber(String idNumber) { this.idNumber = idNumber; }
    public String getPreferencesJson() { return this.preferencesJson; }
    public void setPreferencesJson(String preferencesJson) { this.preferencesJson = preferencesJson; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final GuestProfileRequestDto instance = new GuestProfileRequestDto();
        public Builder name(String name) { instance.name = name; return this; }
        public Builder email(String email) { instance.email = email; return this; }
        public Builder phone(String phone) { instance.phone = phone; return this; }
        public Builder nationality(String nationality) { instance.nationality = nationality; return this; }
        public Builder idDocumentType(String idDocumentType) { instance.idDocumentType = idDocumentType; return this; }
        public Builder idNumber(String idNumber) { instance.idNumber = idNumber; return this; }
        public Builder preferencesJson(String preferencesJson) { instance.preferencesJson = preferencesJson; return this; }
        public GuestProfileRequestDto build() { return instance; }
    }
}
