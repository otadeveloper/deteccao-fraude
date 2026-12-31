package com.renato.fraude_api.dto;
import java.math.BigDecimal;
import jakarta.validation.constraints.*;

public record Transaction(
    @NotNull @Positive(message = "Valor deve ser maior que 0") BigDecimal amount, 
    @NotBlank String city, 
    @NotNull @Min(0) @Max(23) Integer time,
    @NotBlank String type) {
    
}
