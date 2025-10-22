package com.capstone.banking.locker.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/lockers")
public class LockerController {

    @GetMapping
    public ResponseEntity<?> list() {
        return ResponseEntity.ok(List.of(Map.of("lockerId", 1, "status", "ALLOCATED")));
    }
}


