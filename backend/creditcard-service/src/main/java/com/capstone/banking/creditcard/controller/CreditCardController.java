package com.capstone.banking.creditcard.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/creditcards")
public class CreditCardController {

    @GetMapping
    public ResponseEntity<?> list() {
        return ResponseEntity.ok(List.of(Map.of("cardNumber", "**** **** **** 1234")));
    }
}


