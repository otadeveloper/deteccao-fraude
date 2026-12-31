package com.renato.fraude_api.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.renato.fraude_api.dto.AnalysisResult;
import com.renato.fraude_api.dto.Transaction;
import com.renato.fraude_api.model.TransactionAnalysis;
import com.renato.fraude_api.repository.TransactionAnalysisRepository;
import com.renato.fraude_api.service.FraudService;

import org.springframework.web.bind.annotation.CrossOrigin;

import jakarta.validation.Valid;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
public class TransactionController {
    private final FraudService fraudService;
    private final TransactionAnalysisRepository repository;

    public TransactionController(FraudService fraudService, TransactionAnalysisRepository repository) {
        this.fraudService = fraudService;
        this.repository = repository;
    }

    @PostMapping("/transaction")
    public AnalysisResult receive(@Valid @RequestBody Transaction transaction) {
        repository.save(new TransactionAnalysis(transaction, fraudService.analyze(transaction)));
        return fraudService.analyze(transaction);
    }
}
