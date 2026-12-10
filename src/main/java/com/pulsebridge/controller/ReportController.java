package com.pulsebridge.controller;

import com.pulsebridge.service.ReportService;
import org.springframework.web.bind.annotation.*;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/reports")
public class ReportController {
    private final ReportService reportService;
    public ReportController(ReportService reportService) { this.reportService = reportService; }

    @GetMapping("/summary")
    public CompletableFuture<String> summary() { return reportService.generateSummary(); }
}
