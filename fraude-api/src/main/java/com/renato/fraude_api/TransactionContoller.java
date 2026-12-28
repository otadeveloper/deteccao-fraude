package com.renato.fraude_api;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TransactionContoller {
    @PostMapping("/transaction")
    public Transaction receive(@RequestBody Transaction transaction) {
        return transaction;
    }
}
