package com.xeovln.supplier_audit;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SupplierAuditRepository extends JpaRepository<SupplierAudit, Long> {
    // 이거 한 줄만 써도 findAll(), save(), findById() 같은 기능이 자동으로 다 생김
}