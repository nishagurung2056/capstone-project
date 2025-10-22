package com.capstone.banking.giftcard.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/giftcards")
public class GiftCardController {

    @GetMapping
    public ResponseEntity<?> list() {
        return ResponseEntity.ok(List.of(Map.of("code", "GIFT-1234", "balance", 50)));
    }
}


