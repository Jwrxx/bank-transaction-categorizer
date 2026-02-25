package com.example.transactioncategorizer.controller;

import com.example.transactioncategorizer.service.SummaryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.YearMonth;


@Controller
public class DashboardController {

    private final SummaryService summaryService;

    public DashboardController(SummaryService summaryService) {
        this.summaryService = summaryService;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/dashboard";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        YearMonth month = YearMonth.now();
        model.addAttribute("month", month.toString());
        model.addAttribute("rows", summaryService.summaryForMonth(month));
        return "dashboard";
    }

}
