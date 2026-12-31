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
}
