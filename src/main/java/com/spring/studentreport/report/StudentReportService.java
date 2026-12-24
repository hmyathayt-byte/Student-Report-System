
package com.spring.studentreport.report;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.spring.studentreport.entity.Student;
import com.spring.studentreport.service.StudentService;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

@Service
public class StudentReportService {

    private final StudentService studentService;

    public StudentReportService(StudentService studentService) {
        this.studentService = studentService;
    }

    // Generate PDF Report
    public byte[] generateStudentsPdf() throws JRException {

        List<Student> students = studentService.getAllStudents();

        String path = "reports/students_report.jrxml";

        InputStream reportStream = getClass()
                .getClassLoader()
                .getResourceAsStream(path);

        if (reportStream == null) {
            throw new IllegalStateException(
                "students_report.jrxml not found in resources/reports"
            );
        }

        try (InputStream input = reportStream) {

            JasperReport jasperReport =
                    JasperCompileManager.compileReport(input);

            JRBeanCollectionDataSource dataSource =
                    new JRBeanCollectionDataSource(students);

            Map<String, Object> parameters = new HashMap<>();

            JasperPrint jasperPrint = JasperFillManager.fillReport(
                    jasperReport,
                    parameters,
                    dataSource
            );

            return JasperExportManager.exportReportToPdf(jasperPrint);

        } catch (IOException e) {
            throw new JRException(
                "Error closing report input stream", e
            );
        }
    } // PDF method ends here


    // Generate Excel Report
    public byte[] generateStudentsExcel() throws IOException {

        List<Student> students = studentService.getAllStudents();

        try (Workbook workbook = new XSSFWorkbook();
             ByteArrayOutputStream outputStream =
                     new ByteArrayOutputStream()) {

            Sheet sheet = workbook.createSheet("Students");

            // Header
            String[] columns = {
                "ID", "Name", "Email", "Course", "Phone"
            };

            Row headerRow = sheet.createRow(0);

            for (int i = 0; i < columns.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(columns[i]);
            }

            // Student Data
            int rowNum = 1;

            for (Student student : students) {

                Row row = sheet.createRow(rowNum++);

                row.createCell(0).setCellValue(
                    student.getId() != null ? student.getId() : 0
                );

                row.createCell(1).setCellValue(
                    student.getName() != null ? student.getName() : ""
                );

                row.createCell(2).setCellValue(
                    student.getEmail() != null ? student.getEmail() : ""
                );

                row.createCell(3).setCellValue(
                    student.getCourse() != null ? student.getCourse() : ""
                );

                row.createCell(4).setCellValue(
                    student.getPhone() != null ? student.getPhone() : ""
                );
            }

            // Auto adjust column width
            for (int i = 0; i < columns.length; i++) {
                sheet.autoSizeColumn(i);
            }

            // Export Excel
            workbook.write(outputStream);

            return outputStream.toByteArray();
        }
    }
}
