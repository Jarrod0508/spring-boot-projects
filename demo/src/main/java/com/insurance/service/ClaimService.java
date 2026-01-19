package com.insurance.service;

import com.insurance.model.ClaimEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class ClaimService {
    private static final String TOPIC = "claims-topic";
    private static final Logger log = LoggerFactory.getLogger(ClaimService.class);

    private final KafkaTemplate<String, ClaimEvent> kafkaTemplate;

    public ClaimService(KafkaTemplate<String, ClaimEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void submitClaim(ClaimEvent claim) {
        claim.setClaimId(UUID.randomUUID().toString());
        claim.setStatus("SUBMITTED");
        claim.setTimestamp(LocalDateTime.now());
        sendClaimEvent(claim);
    }

    public void approveClaim(String id, ClaimEvent claim) {
        claim.setClaimId(id);
        claim.setStatus("APPROVED");
        claim.setTimestamp(LocalDateTime.now());
        sendClaimEvent(claim);
    }

    public void rejectClaim(String id, ClaimEvent claim) {
        claim.setClaimId(id);
        claim.setStatus("REJECTED");
        claim.setTimestamp(LocalDateTime.now());
        sendClaimEvent(claim);
    }

    public void payClaim(String id, ClaimEvent claim) {
        claim.setClaimId(id);
        claim.setStatus("PAID");
        claim.setTimestamp(LocalDateTime.now());
        sendClaimEvent(claim);
    }

    public void sendClaimEvent(ClaimEvent event) {
        kafkaTemplate.send(TOPIC, event.getClaimId(), event);
        log.info("Claim sent to Kafka: {}", event);
    }
}
