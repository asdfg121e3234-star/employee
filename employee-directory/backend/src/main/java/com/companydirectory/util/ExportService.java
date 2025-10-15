package com.companydirectory.util;

import com.companydirectory.model.Employee;
import com.companydirectory.repository.EmployeeRepository;
import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@Service
public class ExportService {
    private final EmployeeRepository employeeRepository;

    public ExportService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public void exportEmployeesExcel(HttpServletResponse response) throws IOException {
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=employees.xlsx");
        List<Employee> employees = employeeRepository.findAll();
        try (XSSFWorkbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Employees");
            int rowIdx = 0;
            Row header = sheet.createRow(rowIdx++);
            header.createCell(0).setCellValue("ID");
            header.createCell(1).setCellValue("Name");
            header.createCell(2).setCellValue("Email");
            for (Employee e : employees) {
                Row row = sheet.createRow(rowIdx++);
                row.createCell(0).setCellValue(e.getId());
                row.createCell(1).setCellValue(e.getFirstName() + " " + e.getLastName());
                row.createCell(2).setCellValue(e.getEmail());
            }
            workbook.write(response.getOutputStream());
        }
    }

    public void exportEmployeesPdf(HttpServletResponse response) throws IOException {
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=employees.pdf");
        List<Employee> employees = employeeRepository.findAll();
        Document doc = new Document();
        try {
            PdfWriter.getInstance(doc, response.getOutputStream());
            doc.open();
            doc.add(new Paragraph("Employees"));
            for (Employee e : employees) {
                doc.add(new Paragraph(e.getId() + " - " + e.getFirstName() + " " + e.getLastName() + " <" + e.getEmail() + ">"));
            }
            doc.close();
        } catch (DocumentException ex) {
            throw new IOException("PDF generation error", ex);
        }
    }
}
