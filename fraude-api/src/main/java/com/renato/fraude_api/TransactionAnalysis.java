package com.renato.fraude_api;

import java.math.BigDecimal;
import jakarta.persistence.*;

@Entity
public class TransactionAnalysis {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private BigDecimal amount;
    private String city;
    private Integer time;
    private String type;
    private Integer score;
    private Boolean suspicious;

    public TransactionAnalysis() {
    }

    public TransactionAnalysis(Transaction t, AnalysisResult r) {
        this.amount = t.amount();
        this.city = t.city();
        this.time = t.time();
        this.type = t.type();
        this.score = r.score();
        this.suspicious = r.suspicious();
    }


}
