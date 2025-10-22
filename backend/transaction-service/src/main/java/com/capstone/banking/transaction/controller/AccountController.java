package com.capstone.banking.transaction.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/transactions")
public class AccountController {

    @GetMapping
    public ResponseEntity<?> listTransactions() {
        return ResponseEntity.ok(List.of(Map.of("id", 1, "amount", 100.0)));
    }

    @PostMapping("/transfer")
    public ResponseEntity<?> transfer(@RequestBody Map<String, Object> body) {
        // Placeholder: perform transfer between accounts
        String from = (String) body.get("fromAccount");
        String to = (String) body.get("toAccount");
        BigDecimal amount = new BigDecimal(String.valueOf(body.get("amount")));
        return ResponseEntity.ok(Map.of("status", "OK", "from", from, "to", to, "amount", amount));
    }
}


