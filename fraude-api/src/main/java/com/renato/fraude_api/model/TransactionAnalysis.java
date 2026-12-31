package com.renato.fraude_api.model;

import java.math.BigDecimal;

import com.renato.fraude_api.dto.AnalysisResult;
import com.renato.fraude_api.dto.Transaction;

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

    public Long getId() {
        return id;
    }
    public BigDecimal getAmount() {
        return amount;
    }
    public String getCity() {
        return city;
    }
    public Integer getTime() {
        return time;
    }
    public String getType() {
        return type;
    }
    public Integer getScore() {
        return score;
    }
    public Boolean isSuspicious() {
        return suspicious;
    }
}
