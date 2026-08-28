package com.xeovln.supplier_audit;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.time.LocalDateTime;

@Controller
public class DefectReportController {

    private final DefectReportRepository repository;

    public DefectReportController(DefectReportRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/")
    public String list(@RequestParam(required = false) String defectSymptom,
                       @RequestParam(required = false) String defectCause,
                       @RequestParam(required = false) String name,
                       Model model) {

        // 검색창 비워두고 검색하면 빈 문자열("")로 넘어와서, 쿼리의 null 체크가 안 먹히므로 null로 변환
        if (defectSymptom != null && defectSymptom.isEmpty()) {
            defectSymptom = null;
        }
        if (defectCause != null && defectCause.isEmpty()) {
            defectCause = null;
        }
        if (name != null && name.isEmpty()) {
            name = null;
        }

        model.addAttribute("reports", repository.search(defectSymptom, defectCause, name));
        model.addAttribute("defectSymptom", defectSymptom);
        model.addAttribute("defectCause", defectCause);
        model.addAttribute("name", name);
        return "list";
    }

    @GetMapping("/report/{reportSeq}/fragment")
    public String detailFragment(@PathVariable Long reportSeq, Model model) {
        DefectReport report = repository.findById(reportSeq).orElseThrow();
        model.addAttribute("report", report);
        model.addAttribute("isNew", false);
        return "report-form :: formContent"; // report-form.html 중 formContent 조각만 반환
    }

    @GetMapping("/report/new/fragment")
    public String newFragment(Model model) {
        model.addAttribute("report", new DefectReport());
        model.addAttribute("isNew", true);
        return "report-form :: formContent";
    }

    // 폼 input name이 Entity 필드명과 같아서 Spring이 자동으로 값을 채워 넘겨줌
    @PostMapping("/report/save")
    public String save(DefectReport defectReport) {
        defectReport.setCreator("관리자");
        defectReport.setCreatedAt(LocalDateTime.now());
        repository.save(defectReport);
        return "redirect:/";
    }

    @PostMapping("/report/{reportSeq}/delete")
    public String delete(@PathVariable Long reportSeq) {
        repository.deleteById(reportSeq);
        return "redirect:/";
    }
}