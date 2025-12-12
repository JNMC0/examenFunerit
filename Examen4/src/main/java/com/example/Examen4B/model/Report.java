package com.example.Examen4B.model;

import java.time.LocalDate;

public class Report {
    private Long id;
    private String productName;
    private String problemDescription;
    private LocalDate reportDate;
    private boolean resolved;

    public Report() {}

    public Report(Long id, String productName, String problemDescription, LocalDate reportDate) {
        this.id = id;
        this.productName = productName;
        this.problemDescription = problemDescription;
        this.reportDate = reportDate;
        this.resolved = false;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public LocalDate getReportDate() {
        return reportDate;
    }

    public void setReportDate(LocalDate reportDate) {
        this.reportDate = reportDate;
    }

    public boolean isResolved() {
        return resolved;
    }

    public void setResolved(boolean resolved) {
        this.resolved = resolved;
    }
}