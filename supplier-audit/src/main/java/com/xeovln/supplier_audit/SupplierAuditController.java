package com.xeovln.supplier_audit;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SupplierAuditController {

    private final SupplierAuditRepository repository;

    // 생성자: Repository를 Controller가 쓸 수 있게 넘겨받음
    public SupplierAuditController(SupplierAuditRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/")  // 브라우저에서 localhost:8080/ 로 들어오면 이 메서드 실행
    public String list(Model model) {
        model.addAttribute("audits", repository.findAll()); // DB 데이터 전부 가져와서 화면에 넘김
        return "list"; // templates/list.html 을 보여줘라
    }
}