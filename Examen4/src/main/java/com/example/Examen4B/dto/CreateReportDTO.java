package com.example.Examen4B.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class CreateReportDTO {

    @NotBlank(message = "nombre del producto es requerido")
    private String productName;

    @NotBlank(message = "descripcion del problema es requerida")
    private String problemDescription;

    @NotBlank(message = "reportDate es requerido")
    @Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}$", message = "sigue el formato YYYY-MM-DD")
    private String reportDate;

    // Getters and Setters
    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProblemDescription() {
        return problemDescription;
    }

    public void setProblemDescription(String problemDescription) {
        this.problemDescription = problemDescription;
    }

    public String getReportDate() {
        return reportDate;
    }

    public void setReportDate(String reportDate) {
        this.reportDate = reportDate;
    }
}