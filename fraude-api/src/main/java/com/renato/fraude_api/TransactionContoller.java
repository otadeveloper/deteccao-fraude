package com.renato.fraude_api;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
public class TransactionContoller {
    @PostMapping("/transaction")
    public Transaction receive(@Valid @RequestBody Transaction transaction) {
        return transaction;
    }
}
