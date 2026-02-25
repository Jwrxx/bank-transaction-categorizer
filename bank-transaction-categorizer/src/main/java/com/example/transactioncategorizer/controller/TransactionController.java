package com.example.transactioncategorizer.controller;

import com.example.transactioncategorizer.dto.transaction.TransactionRequest;
import com.example.transactioncategorizer.dto.transaction.TransactionResponse;
import com.example.transactioncategorizer.entity.Transaction;
import com.example.transactioncategorizer.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TransactionResponse create(@Valid @RequestBody TransactionRequest request) {

        Transaction tx = new Transaction();
        tx.setMerchant(request.getMerchant());
        tx.setDescription(request.getDescription());
        tx.setAmount(request.getAmount());
        tx.setDate(request.getDate());

        Transaction saved = transactionService.create(tx);

        return new TransactionResponse(
                saved.getId(),
                saved.getMerchant(),
                saved.getDescription(),
                saved.getAmount(),
                saved.getDate(),
                saved.getCategory(),
                saved.getConfidence()
        );
    }

    @GetMapping
    public List<TransactionResponse> list(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) LocalDate startDate,
            @RequestParam(required = false) LocalDate endDate
    ) {
        return transactionService.listFiltered(category, startDate, endDate).stream()
                .map(t -> new TransactionResponse(
                        t.getId(),
                        t.getMerchant(),
                        t.getDescription(),
                        t.getAmount(),
                        t.getDate(),
                        t.getCategory(),
                        t.getConfidence()
                ))
                .toList();
    }

}
