package com.example.assesment.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class AssessmentEventProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public AssessmentEventProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    // Send Assessment event
    public void sendAssessmentEvent(String message) {
        kafkaTemplate.send("assessment-submitted", message);
        System.out.println("Sent Assessment event to Kafka: " + message);
    }

    // Send Assignment event
    public void sendAssignmentEvent(String message) {
        kafkaTemplate.send("assignment-submitted", message);
        System.out.println("Sent Assignment event to Kafka: " + message);
    }
}
