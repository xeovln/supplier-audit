package com.xeovln.supplier_audit;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity // "이 클래스 = DB 테이블" 표시
@Table(name = "supplier_audit") // 연결할 테이블 이름
public class SupplierAudit {

    @Id // 기본키(PK)
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 값 자동 생성
    @Column(name = "audit_seq")
    private Long auditSeq;

    @Column(name = "audit_id")
    private String auditId;

    private String status; //DB 컬럼명이랑 같으면 @Column 생략 가능

    @Column (name = "supplier_name")
    private String supplierName;

    private String title;

    @Column(name = "eval_date")
    private LocalDate evalDate; // 날짜만 (시간 없음)

    @Column(name = "overall_result")
    private String overallResult;

    @Column(name = "ai_done_count")
    private Integer aiDoneCount;

    @Column(name = "ai_total_count")
    private Integer aiTotalCount;


    private String creator;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Long getAuditSeq() {
        return auditSeq;
    }

    public void setAuditSeq(Long auditSeq) {
        this.auditSeq = auditSeq;
    }

    public String getAuditId() {
        return auditId;
    }

    public void setAuditId(String auditId) {
        this.auditId = auditId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

    public LocalDate getEvalDate() {
        return evalDate;
    }

    public void setEvalDate(LocalDate evalDate) {
        this.evalDate = evalDate;
    }

    public String getOverallResult() {
        return overallResult;
    }

    public void setOverallResult(String overallResult) {
        this.overallResult = overallResult;
    }

    public Integer getAiDoneCount() {
        return aiDoneCount;
    }

    public void setAiDoneCount(Integer aiDoneCount) {
        this.aiDoneCount = aiDoneCount;
    }

    public Integer getAiTotalCount() {
        return aiTotalCount;
    }

    public void setAiTotalCount(Integer aiTotalCount) {
        this.aiTotalCount = aiTotalCount;
    }

    public String getCreator() {
        return creator;
    }

    public void setCreator(String creator) {
        this.creator = creator;
    }

    public LocalDateTime getCreateAT() {
        return createAT;
    }

    public void setCreateAT(LocalDateTime createAT) {
        this.createAT = createAT;
    }

    public String getUpdater() {
        return updater;
    }

    public void setUpdater(String updater) {
        this.updater = updater;
    }

    public LocalDateTime getUpdateAT() {
        return updateAT;
    }

    public void setUpdateAT(LocalDateTime updateAT) {
        this.updateAT = updateAT;
    }

    @Column(name = "created_at")
    private LocalDateTime createAT; //날짜+시간

    private String updater;

    @Column(name = "updated_at")
    private LocalDateTime updateAT;
}
