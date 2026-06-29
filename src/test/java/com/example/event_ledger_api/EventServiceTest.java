package com.example.event_ledger_api;

import com.example.event_ledger_api.dto.EventRequest;
import com.example.event_ledger_api.model.EventType;
import com.example.event_ledger_api.service.EventService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class EventServiceTest {

    @Autowired
    EventService service;

    @Test
    void testBalance() {

        EventRequest r1 = new EventRequest();
        r1.eventId = "1";
        r1.accountId = "A1";
        r1.type = EventType.CREDIT;
        r1.amount = 100;
        r1.currency = "USD";
        r1.eventTimestamp = Instant.now();

        service.createEvent(r1);

        EventRequest r2 = new EventRequest();
        r2.eventId = "2";
        r2.accountId = "A1";
        r2.type = EventType.DEBIT;
        r2.amount = 40;
        r2.currency = "USD";
        r2.eventTimestamp = Instant.now();

        service.createEvent(r2);

        assertEquals(60.0, service.getBalance("A1"));
    }

    @Test
    void testIdempotency() {
        EventRequest r = new EventRequest();
        r.eventId = "X1";
        r.accountId = "A2";
        r.type = EventType.CREDIT;
        r.amount = 50;
        r.currency = "USD";
        r.eventTimestamp = Instant.now();

        service.createEvent(r);
        service.createEvent(r);

        assertEquals(50.0, service.getBalance("A2"));
    }
}