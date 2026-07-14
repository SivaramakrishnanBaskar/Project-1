package com.staynest.serviceimpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.staynest.config.ResourceNotFoundException;
import com.staynest.dto.response.HospitalityReportResponseDto;
import com.staynest.entity.HospitalityReport;
import com.staynest.repository.HospitalityReportRepository;
import com.staynest.service.HospitalityReportService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class HospitalityReportServiceImpl implements HospitalityReportService {
    private static final Logger log = LoggerFactory.getLogger(HospitalityReportServiceImpl.class);

    private final HospitalityReportRepository reportRepository;

    private HospitalityReportResponseDto toDto(HospitalityReport r) {
        return HospitalityReportResponseDto.builder()
                .reportId(r.getReportId()).scope(r.getScope())
                .metrics(r.getMetrics()).generatedDate(r.getGeneratedDate()).build();
    }


    public HospitalityReportServiceImpl(HospitalityReportRepository reportRepository) {
        this.reportRepository = reportRepository;
    }
    @Override
    public HospitalityReportResponseDto generateReport(String scope) {
        log.info("Generating report for scope: {}", scope);
        String metrics = "{\"OccupancyRate\":78,\"ADR\":4500,\"RevPAR\":3510,\"AvgLengthOfStay\":2.5,\"FBRevenue\":120000,\"GuestSatisfactionScore\":4.2}";
        HospitalityReport report = HospitalityReport.builder().scope(scope).metrics(metrics).build();
        return toDto(reportRepository.save(report));
    }

    @Override
    public List<HospitalityReportResponseDto> getAllReports() {
        return reportRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public HospitalityReportResponseDto getReportById(Integer id) {
        return toDto(reportRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Report not found: " + id)));
    }
}
