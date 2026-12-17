package com.example.studentmanagement.controller;

import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.repository.StudentRepository;
import org.apache.poi.ss.usermodel.*;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.InputStream;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")
public class ExcelImportController {
    private final StudentRepository repository;

    public ExcelImportController(StudentRepository repository) {
        this.repository = repository;
    }

    // Excel columns: Student Name, Father Name, Mother Name, DOB, Gender, Class
    // DOB should be an Excel date cell or yyyy-MM-dd text.
    @PostMapping(value = "/import", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public String importExcel(@RequestParam("file") MultipartFile file) throws Exception {
        if (file.isEmpty()) return "Please select an Excel file.";

        List<Student> students = new ArrayList<>();
        try (InputStream input = file.getInputStream(); Workbook workbook = WorkbookFactory.create(input)) {
            Sheet sheet = workbook.getSheetAt(0);
            DataFormatter formatter = new DataFormatter();

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;

                String name = formatter.formatCellValue(row.getCell(0)).trim();
                if (name.isEmpty()) continue;

                String father = formatter.formatCellValue(row.getCell(1)).trim();
                String mother = formatter.formatCellValue(row.getCell(2)).trim();
                Cell dobCell = row.getCell(3);
                LocalDate dob;
                if (dobCell != null && dobCell.getCellType() == CellType.NUMERIC && DateUtil.isCellDateFormatted(dobCell)) {
                    dob = dobCell.getLocalDateTimeCellValue().toLocalDate();
                } else {
                    dob = LocalDate.parse(formatter.formatCellValue(dobCell).trim());
                }
                String gender = formatter.formatCellValue(row.getCell(4)).trim();
                String className = formatter.formatCellValue(row.getCell(5)).trim();
                students.add(new Student(name, father, mother, dob, gender, className));
            }
        }
        repository.saveAll(students);
        return "Successfully imported " + students.size() + " student(s).";
    }
}
