package com.renato.fraude_api;

import java.math.BigDecimal;
import org.springframework.stereotype.Service;

@Service
public class FraudService {
    private static final BigDecimal LIMIT = new BigDecimal("5000");
    private static final int LAST_EARLY_HOUR = 5;
    public AnalysisResult analyze(Transaction transaction) {
        if (transaction.amount().compareTo(LIMIT) > 0 && transaction.time() <= LAST_EARLY_HOUR) {
            return new AnalysisResult(true, "Transação suspeita: valor acima do limite");
        }
        return new AnalysisResult(false, "Transação normal");
    }
}
