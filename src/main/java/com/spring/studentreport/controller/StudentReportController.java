
package com.spring.studentreport.controller;

import java.io.IOException;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.studentreport.report.StudentReportService;

import net.sf.jasperreports.engine.JRException;

@RestController
@RequestMapping("/api/students/report")
@CrossOrigin(origins = "http://localhost:5173")
public class StudentReportController {

    private final StudentReportService reportService;

    public StudentReportController(StudentReportService reportService) {
        this.reportService = reportService;
    }

    // Download PDF
    @GetMapping("/pdf")
    public ResponseEntity<byte[]> downloadStudentsPdf()
            throws JRException {

        byte[] pdfData = reportService.generateStudentsPdf();

        HttpHeaders headers = new HttpHeaders();

        headers.setContentType(MediaType.APPLICATION_PDF);

        headers.setContentDispositionFormData(
            "attachment",
            "students_report.pdf"
        );

        return ResponseEntity.ok()
                .headers(headers)
                .body(pdfData);
    }

    // Download Excel
    @GetMapping("/excel")
    public ResponseEntity<byte[]> downloadStudentsExcel()
            throws IOException {

        byte[] excelData = reportService.generateStudentsExcel();

        HttpHeaders headers = new HttpHeaders();

        headers.setContentType(
            MediaType.parseMediaType(
                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"
            )
        );

        headers.setContentDispositionFormData(
            "attachment",
            "students_report.xlsx"
        );

        return ResponseEntity.ok()
                .headers(headers)
                .body(excelData);
    }
}
