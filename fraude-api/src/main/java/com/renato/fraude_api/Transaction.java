package com.renato.fraude_api;
import java.math.BigDecimal;

public record Transaction(BigDecimal amount, String city, int time) {
    
}
