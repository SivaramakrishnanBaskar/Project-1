package com.staynest.dto.response;

import java.time.LocalDateTime;

public class HospitalityReportResponseDto {
    private Integer reportId;
    private String scope;
    private String metrics;
    private LocalDateTime generatedDate;

    public HospitalityReportResponseDto() {}

    public Integer getReportId() { return this.reportId; }
    public void setReportId(Integer reportId) { this.reportId = reportId; }
    public String getScope() { return this.scope; }
    public void setScope(String scope) { this.scope = scope; }
    public String getMetrics() { return this.metrics; }
    public void setMetrics(String metrics) { this.metrics = metrics; }
    public LocalDateTime getGeneratedDate() { return this.generatedDate; }
    public void setGeneratedDate(LocalDateTime generatedDate) { this.generatedDate = generatedDate; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final HospitalityReportResponseDto instance = new HospitalityReportResponseDto();
        public Builder reportId(Integer reportId) { instance.reportId = reportId; return this; }
        public Builder scope(String scope) { instance.scope = scope; return this; }
        public Builder metrics(String metrics) { instance.metrics = metrics; return this; }
        public Builder generatedDate(LocalDateTime generatedDate) { instance.generatedDate = generatedDate; return this; }
        public HospitalityReportResponseDto build() { return instance; }
    }
}
