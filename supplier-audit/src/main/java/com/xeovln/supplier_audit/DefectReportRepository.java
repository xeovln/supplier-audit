package com.xeovln.supplier_audit;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface DefectReportRepository extends JpaRepository<DefectReport, Long> {

    // ":param IS NULL OR ..." 패턴: 파라미터가 null이면 그 조건은 무시되고 전체 통과 (선택적 검색 필터)
    @Query("SELECT r FROM DefectReport r WHERE " +
            "(:defectSymptom IS NULL OR r.defectSymptom = :defectSymptom) AND " +
            "(:defectCause IS NULL OR r.defectCause = :defectCause) AND " +
            "(:name IS NULL OR r.name LIKE %:name%)")
    List<DefectReport> search(@Param("defectSymptom") String defectSymptom,
                              @Param("defectCause") String defectCause,
                              @Param("name") String name);
}