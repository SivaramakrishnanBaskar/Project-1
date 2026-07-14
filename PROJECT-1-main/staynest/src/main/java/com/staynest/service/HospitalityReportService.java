package com.staynest.service;

import com.staynest.dto.response.HospitalityReportResponseDto;
import java.util.List;

public interface HospitalityReportService {
    HospitalityReportResponseDto generateReport(String scope);
    List<HospitalityReportResponseDto> getAllReports();
    HospitalityReportResponseDto getReportById(Integer id);
}
