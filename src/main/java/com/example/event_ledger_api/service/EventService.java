package com.example.event_ledger_api.service;
import com.example.event_ledger_api.dto.EventRequest;
import com.example.event_ledger_api.entity.Event;
import com.example.event_ledger_api.exception.BadRequestException;
import com.example.event_ledger_api.model.EventType;
import com.example.event_ledger_api.repo.EventRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class EventService {

    private final EventRepository repo;

    public EventService(EventRepository repo) {
        this.repo = repo;
    }

    public Event createEvent(EventRequest req) {

        if (req.amount <= 0)
            throw new BadRequestException("Amount must be > 0");

        if (req.type != EventType.CREDIT && req.type != EventType.DEBIT)
            throw new BadRequestException("Invalid event type");

        Optional<Event> existing = repo.findById(req.eventId);

        if (existing.isPresent()) {
            return existing.get(); // idempotency
        }

        Event e = new Event();
        e.setEventId(req.eventId);
        e.setAccountId(req.accountId);
        e.setType(req.type);
        e.setAmount(req.amount);
        e.setCurrency(req.currency);
        e.setEventTimestamp(req.eventTimestamp);
        e.setMetadata(req.metadata != null ? req.metadata.toString() : null);

        return repo.save(e);
    }

    public Event getEvent(String id) {
        return repo.findById(id)
                .orElseThrow(() -> new BadRequestException("Event not found"));
    }

    public List<Event> getEvents(String accountId) {
        List<Event> events = repo.findByAccountId(accountId);
        events.sort(Comparator.comparing(Event::getEventTimestamp));
        return events;
    }

    public double getBalance(String accountId) {
        List<Event> events = repo.findByAccountId(accountId);

        double balance = 0;

        for (Event e : events) {
            if (e.getType() == EventType.CREDIT)
                balance += e.getAmount();
            else
                balance -= e.getAmount();
        }

        return balance;
    }
}