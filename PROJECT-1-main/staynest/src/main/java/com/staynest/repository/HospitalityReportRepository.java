package com.staynest.repository;

import com.staynest.entity.HospitalityReport;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface HospitalityReportRepository extends JpaRepository<HospitalityReport, Integer> {
    List<HospitalityReport> findByScope(String scope);
}
