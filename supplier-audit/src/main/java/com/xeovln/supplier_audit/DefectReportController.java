package com.xeovln.supplier_audit;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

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
}