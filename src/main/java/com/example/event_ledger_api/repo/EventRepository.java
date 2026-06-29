package com.example.event_ledger_api.repo;


import com.example.event_ledger_api.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EventRepository extends JpaRepository<Event, String> {
    List<Event> findByAccountId(String accountId);
}