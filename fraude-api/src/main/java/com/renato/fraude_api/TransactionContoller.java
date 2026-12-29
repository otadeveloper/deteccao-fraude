package com.renato.fraude_api;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;

import jakarta.validation.Valid;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
public class TransactionContoller {
    @PostMapping("/transaction")
    public Transaction receive(@Valid @RequestBody Transaction transaction) {
        return transaction;
    }
}
