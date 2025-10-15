package com.companydirectory.controller;

import com.companydirectory.service.ReportService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/api/admin/reports")
public class ExportController {
    private final ReportService reportService;
    public ExportController(ReportService reportService) { this.reportService = reportService; }

    @GetMapping("/employees/excel")
    public void exportExcel(HttpServletResponse response) throws java.io.IOException { reportService.exportEmployeesExcel(response); }

    @GetMapping("/employees/pdf")
    public void exportPdf(HttpServletResponse response) throws java.io.IOException { reportService.exportEmployeesPdf(response); }
}
 