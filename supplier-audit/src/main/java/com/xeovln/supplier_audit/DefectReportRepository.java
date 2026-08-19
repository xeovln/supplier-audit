package com.xeovln.supplier_audit;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface DefectReportRepository extends JpaRepository<DefectReport, Long> {

    @Query("SELECT r FROM DefectReport r WHERE " +
            "(:defectSymptom IS NULL OR r.defectSymptom = :defectSymptom) AND " +
            "(:defectCause IS NULL OR r.defectCause = :defectCause) AND " +
            "(:name IS NULL OR r.name LIKE %:name%)")
    List<DefectReport> search(@Param("defectSymptom") String defectSymptom,
                              @Param("defectCause") String defectCause,
                              @Param("name") String name);
}
