package com.renato.fraude_api;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;

import jakarta.validation.Valid;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
public class TransactionController {
    private final FraudService fraudService;

    public TransactionController(FraudService fraudService) {
        this.fraudService = fraudService;
    }

    @PostMapping("/transaction")
    public AnalysisResult receive(@Valid @RequestBody Transaction transaction) {
        return fraudService.analyze(transaction);
    }
}
