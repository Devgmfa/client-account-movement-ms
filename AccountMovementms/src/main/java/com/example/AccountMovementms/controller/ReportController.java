package com.example.AccountMovementms.controller;

import com.example.AccountMovementms.dto.ReportDTO;
import com.example.AccountMovementms.service.ReportService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.List;


@RestController
@RequestMapping("/api/reportes")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping
    public ResponseEntity<List<ReportDTO>> getReport(
            @RequestParam String cliente,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaDesde,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaHasta) {

        LocalDateTime startDate = fechaDesde.atStartOfDay();
        LocalDateTime endDate = fechaHasta.atTime(23, 59, 59);

        return ResponseEntity.ok(reportService.getReport(cliente, startDate, endDate));
    }
}