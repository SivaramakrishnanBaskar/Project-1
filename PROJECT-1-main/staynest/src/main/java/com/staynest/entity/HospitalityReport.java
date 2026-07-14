package com.staynest.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "HospitalityReport")
public class HospitalityReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ReportID")
    private Integer reportId;

    @Column(name = "Scope", length = 50)
    private String scope;

    @Column(name = "Metrics", columnDefinition = "TEXT")
    private String metrics;

    @CreationTimestamp
    @Column(name = "GeneratedDate", updatable = false)
    private LocalDateTime generatedDate;

    public HospitalityReport() {}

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
        private final HospitalityReport instance = new HospitalityReport();
        public Builder reportId(Integer reportId) { instance.reportId = reportId; return this; }
        public Builder scope(String scope) { instance.scope = scope; return this; }
        public Builder metrics(String metrics) { instance.metrics = metrics; return this; }
        public Builder generatedDate(LocalDateTime generatedDate) { instance.generatedDate = generatedDate; return this; }
        public HospitalityReport build() { return instance; }
    }
}
