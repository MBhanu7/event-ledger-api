package com.example.event_ledger_api.controller;

import com.example.event_ledger_api.dto.EventRequest;
import com.example.event_ledger_api.entity.Event;
import com.example.event_ledger_api.service.EventService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/events")
public class EventController {

    private final EventService service;

    public EventController(EventService service) {
        this.service = service;
    }

    @PostMapping
    public Event create(@Valid @RequestBody EventRequest req) {
        return service.createEvent(req);
    }

    @GetMapping("/{id}")
    public Event get(@PathVariable String id) {
        return service.getEvent(id);
    }

    @GetMapping
    public List<Event> list(@RequestParam String accountId) {
        return service.getEvents(accountId);
    }
}