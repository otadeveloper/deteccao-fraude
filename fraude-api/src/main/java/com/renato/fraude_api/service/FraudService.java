package com.renato.fraude_api.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.renato.fraude_api.dto.AnalysisResult;
import com.renato.fraude_api.dto.Transaction;

@Service
public class FraudService {
    private static final BigDecimal LIMIT = new BigDecimal("5000");
    private static final int LAST_EARLY_HOUR = 5;
    public AnalysisResult analyze(Transaction transaction) {
        int score = 0;
        List<String> reasons = new ArrayList<>();
        if (transaction.amount().compareTo(LIMIT) > 0) {
            score += 50;
            reasons.add("Valor acima do Limite");
        }
        
        if (transaction.time() <= LAST_EARLY_HOUR) {
            score += 30;
            reasons.add("Horário suspeito");
        } 
        
        if ("PIX".equals(transaction.type())) {
            score += 20;
            reasons.add("Transação PIX");

        }
        return new AnalysisResult(score >= 70, score, reasons);
    }
}
