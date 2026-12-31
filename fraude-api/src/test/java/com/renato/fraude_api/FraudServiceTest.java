package com.renato.fraude_api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

import com.renato.fraude_api.dto.AnalysisResult;
import com.renato.fraude_api.dto.Transaction;
import com.renato.fraude_api.service.FraudService;

public class FraudServiceTest {
    private final FraudService service = new FraudService();

    @Test
    void highValueWithPixShouldBeSuspicious() {
        Transaction transaction = new Transaction(new BigDecimal("8000"), "Santos", 14, "PIX");

        AnalysisResult result = service.analyze(transaction);

        assertEquals(70, result.score());
        assertTrue(result.suspicious());   
    }

    @Test
    void highValueWithTedShouldNotBeSuspicious() {
        Transaction transaction = new Transaction(new BigDecimal("8000"), "Santos", 14, "TED");

        AnalysisResult result = service.analyze(transaction);

        assertEquals(50, result.score());
        assertFalse(result.suspicious());
    }

    @Test
    void highValueWithPixAndTimeShouldNotBeSuspicious() {
        Transaction transaction = new Transaction(new BigDecimal("5000"), "Santos", 5, "PIX");

        AnalysisResult result = service.analyze(transaction);

        assertEquals(50, result.score());
        assertFalse(result.suspicious());   
    }
}   
