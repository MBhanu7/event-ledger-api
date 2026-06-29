package com.example.event_ledger_api.dto;


import com.example.event_ledger_api.model.EventType;
import jakarta.validation.constraints.*;

import java.time.Instant;
import java.util.Map;

public class EventRequest {

    @NotBlank
    public String eventId;

    @NotBlank
    public String accountId;

    @NotNull
    public EventType type;

    @Positive
    public double amount;

    @NotBlank
    public String currency;

    @NotNull
    public Instant eventTimestamp;

    public Map<String, Object> metadata;
}
