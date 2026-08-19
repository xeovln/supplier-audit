package com.xeovln.supplier_audit;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "defect_report")
public class DefectReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "report_seq")
    private Long reportSeq;

    @Column(name = "report_id")
    private String reportId;

    private String status;
    private String name;

    @Column(name = "product_code")
    private String productCode;

    @Column(name = "product_name")
    private String productName;

    @Column(name = "product_type")
    private String productType;

    private String grade;
    private String process;

    @Column(name = "lot_no")
    private String lotNo;

    private String supplier;

    @Column(name = "supplier_lot_no")
    private String supplierLotNo;

    @Column(name = "customer_name")
    private String customerName;

    @Column(name = "is_secure")
    private Boolean isSecure;

    @Column(name = "review_result_detail")
    private String reviewResultDetail;

    public String getReviewResultDetail() {
        return reviewResultDetail;
    }

    public void setReviewResultDetail(String reviewResultDetail) {
        this.reviewResultDetail = reviewResultDetail;
    }

    public String getReviewContent() {
        return reviewContent;
    }

    public void setReviewContent(String reviewContent) {
        this.reviewContent = reviewContent;
    }

    @Column(name = "review_content")
    private String reviewContent;

    @Column(name = "defect_symptom")
    private String defectSymptom;

    public Long getReportSeq() {
        return reportSeq;
    }

    public void setReportSeq(Long reportSeq) {
        this.reportSeq = reportSeq;
    }

    public String getReportId() {
        return reportId;
    }

    public void setReportId(String reportId) {
        this.reportId = reportId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductType() {
        return productType;
    }

    public void setProductType(String productType) {
        this.productType = productType;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public String getProcess() {
        return process;
    }

    public void setProcess(String process) {
        this.process = process;
    }

    public String getLotNo() {
        return lotNo;
    }

    public void setLotNo(String lotNo) {
        this.lotNo = lotNo;
    }

    public String getSupplier() {
        return supplier;
    }

    public void setSupplier(String supplier) {
        this.supplier = supplier;
    }

    public String getSupplierLotNo() {
        return supplierLotNo;
    }

    public void setSupplierLotNo(String supplierLotNo) {
        this.supplierLotNo = supplierLotNo;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public Boolean getSecure() {
        return isSecure;
    }

    public void setSecure(Boolean secure) {
        isSecure = secure;
    }

    public String getDefectSymptom() {
        return defectSymptom;
    }

    public void setDefectSymptom(String defectSymptom) {
        this.defectSymptom = defectSymptom;
    }

    public String getOccurrencePlace() {
        return occurrencePlace;
    }

    public void setOccurrencePlace(String occurrencePlace) {
        this.occurrencePlace = occurrencePlace;
    }

    public String getDefectDetail() {
        return defectDetail;
    }

    public void setDefectDetail(String defectDetail) {
        this.defectDetail = defectDetail;
    }

    public String getDefectCause() {
        return defectCause;
    }

    public void setDefectCause(String defectCause) {
        this.defectCause = defectCause;
    }

    public String getProcessResult() {
        return processResult;
    }

    public void setProcessResult(String processResult) {
        this.processResult = processResult;
    }

    public String getCreator() {
        return creator;
    }

    public void setCreator(String creator) {
        this.creator = creator;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getUpdater() {
        return updater;
    }

    public void setUpdater(String updater) {
        this.updater = updater;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Column(name = "occurrence_place")
    private String occurrencePlace;

    @Column(name = "defect_detail")
    private String defectDetail;

    @Column(name = "defect_cause")
    private String defectCause;

    @Column(name = "process_result")
    private String processResult;

    private String creator;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    private String updater;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}