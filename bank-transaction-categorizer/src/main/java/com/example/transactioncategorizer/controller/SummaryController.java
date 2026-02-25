package com.example.transactioncategorizer.controller;

import com.example.transactioncategorizer.dto.summary.CategorySummaryResponse;
import com.example.transactioncategorizer.service.SummaryService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.YearMonth;
import java.util.List;

@RestController
public class SummaryController {

    private final SummaryService summaryService;

    public SummaryController(SummaryService summaryService) {
        this.summaryService = summaryService;
    }

    @GetMapping("/api/summary")
    public List<CategorySummaryResponse> summary(@RequestParam YearMonth month) {
        return summaryService.summaryForMonth(month);
    }

}
