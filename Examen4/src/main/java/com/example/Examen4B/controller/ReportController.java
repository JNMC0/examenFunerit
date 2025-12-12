package com.example.Examen4B.controller;

import com.example.Examen4B.dto.CreateReportDTO;
import com.example.Examen4B.model.Report;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/reports")
@Validated
public class ReportController {

    private final List<Report> reports = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    // 1. Registrar un reporte (POST /reports)
    @PostMapping
    public ResponseEntity<?> createReport(@Valid @RequestBody CreateReportDTO createReportDTO) {
        try {
            // Validar formato de fecha
            LocalDate reportDate = LocalDate.parse(createReportDTO.getReportDate());

            // Crear y guardar el reporte
            Report report = new Report(
                    idCounter.getAndIncrement(),
                    createReportDTO.getProductName(),
                    createReportDTO.getProblemDescription(),
                    reportDate
            );

            reports.add(report);

            return ResponseEntity.status(HttpStatus.CREATED).body(report);

        } catch (DateTimeParseException e) {
            return ResponseEntity.badRequest().body("sigue el formato YYYY-MM-DD");
        }
    }

    // 2. Consultar todos los reportes (GET /reports)
    @GetMapping
    public ResponseEntity<List<Report>> getAllReports() {
        return ResponseEntity.ok(reports);
    }

    // 3. Buscar reportes por nombre (GET /reports/search?name=algo)
    @GetMapping("/search")
    public ResponseEntity<?> searchReportsByName(@RequestParam(name = "name", required = false) String productName) {
        // Validar que el parámetro name sea obligatorio
        if (productName == null || productName.trim().isEmpty()) {
            return ResponseEntity.badRequest().body("nombre del producto es requerido");
        }

        List<Report> matchingReports = reports.stream()
                .filter(report -> report.getProductName().toLowerCase().contains(productName.toLowerCase()))
                .collect(Collectors.toList());

        if (matchingReports.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Producto no encontrado");
        }

        return ResponseEntity.ok(matchingReports);
    }

    // 4. Marcar un reporte como resuelto (PATCH /reports/{id}/resolve)
    @PatchMapping("/{id}/resolve")
    public ResponseEntity<?> resolveReport(@PathVariable Long id) {
        Report report = reports.stream()
                .filter(r -> r.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (report == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("producto no encontrado");
        }

        report.setResolved(true);
        return ResponseEntity.ok(report);
    }
}