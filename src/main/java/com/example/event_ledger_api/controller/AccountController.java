package com.example.event_ledger_api.controller;

import com.example.event_ledger_api.service.EventService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final EventService service;

    public AccountController(EventService service) {
        this.service = service;
    }

    @GetMapping("/{accountId}/balance")
    public Map<String, Double> balance(@PathVariable String accountId) {
        return Map.of("balance", service.getBalance(accountId));
    }
}
