package com.example.AccountMovementms.service;

import com.example.AccountMovementms.dto.ReportDTO;

import java.time.LocalDateTime;
import java.util.List;

public interface ReportService {

    List<ReportDTO> getReport(String clientId, LocalDateTime startDate, LocalDateTime endDate);

}