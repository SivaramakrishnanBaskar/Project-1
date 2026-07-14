package com.staynest.controller;

import com.staynest.dto.response.HospitalityReportResponseDto;
import com.staynest.service.HospitalityReportService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/hospitality-reports")
public class HospitalityReportController {

    private final HospitalityReportService reportService;

    @PostMapping
    public ResponseEntity<HospitalityReportResponseDto> generate(@RequestParam String scope) {
        return ResponseEntity.status(HttpStatus.CREATED).body(reportService.generateReport(scope));
    }

    @GetMapping
    public ResponseEntity<List<HospitalityReportResponseDto>> getAll() {
        return ResponseEntity.ok(reportService.getAllReports());
    }

    @GetMapping("/{id}")
    public ResponseEntity<HospitalityReportResponseDto> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(reportService.getReportById(id));
    }

    public HospitalityReportController(HospitalityReportService reportService) {
        this.reportService = reportService;
    }
}
