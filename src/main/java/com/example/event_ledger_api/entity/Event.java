package com.example.event_ledger_api.entity;


import com.example.event_ledger_api.model.EventType;
import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "events")
public class Event {

    @Id
    private String eventId;

    private String accountId;

    @Enumerated(EnumType.STRING)
    private EventType type;

    private double amount;

    private String currency;

    private Instant eventTimestamp;

    @Lob
    private String metadata;

    public Event() {}

    // getters/setters
    public String getEventId() { return eventId; }
    public void setEventId(String eventId) { this.eventId = eventId; }

    public String getAccountId() { return accountId; }
    public void setAccountId(String accountId) { this.accountId = accountId; }

    public EventType getType() { return type; }
    public void setType(EventType type) { this.type = type; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public Instant getEventTimestamp() { return eventTimestamp; }
    public void setEventTimestamp(Instant eventTimestamp) { this.eventTimestamp = eventTimestamp; }

    public String getMetadata() { return metadata; }
    public void setMetadata(String metadata) { this.metadata = metadata; }
}