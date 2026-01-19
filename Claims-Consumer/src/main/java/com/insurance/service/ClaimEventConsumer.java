package com.insurance.service;

import com.insurance.model.ClaimEvent;
import com.insurance.repository.ClaimRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
@Slf4j
@Service

public class ClaimEventConsumer {

    private final ClaimRepository repository;

    public ClaimEventConsumer(ClaimRepository repository) {
        this.repository = repository;
    }

    @KafkaListener(topics = "claims-topic", groupId = "claim-consumer-group")
    public void consume(ClaimEvent event) {
            event.setLastUpdated(LocalDateTime.now());
            log.info("Consumed: {} - Status: {}", event.getClaimId(), event.getStatus());
            repository.save(event);
    }
}
