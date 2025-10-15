package com.companydirectory.service;

import com.companydirectory.util.ExportService;
import org.springframework.stereotype.Service;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@Service
public class ReportService {
    private final ExportService exportService;

    public ReportService(ExportService exportService) {
        this.exportService = exportService;
    }

    public void exportEmployeesExcel(HttpServletResponse response) throws IOException { exportService.exportEmployeesExcel(response); }
    public void exportEmployeesPdf(HttpServletResponse response) throws IOException { exportService.exportEmployeesPdf(response); }
}
