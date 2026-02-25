package com.example.transactioncategorizer.controller;

import com.example.transactioncategorizer.service.SummaryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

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
    public String dashboard(
            @RequestParam(required = false) String month,
            Model model
    ) {
        YearMonth ym = (month == null || month.isBlank())
                ? YearMonth.now()
                : YearMonth.parse(month);

        model.addAttribute("month", ym.toString());
        model.addAttribute("rows", summaryService.summaryForMonth(ym));
        return "dashboard";
    }

}
