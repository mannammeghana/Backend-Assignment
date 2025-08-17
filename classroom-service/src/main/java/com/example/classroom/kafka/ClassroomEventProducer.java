package com.example.classroom.kafka;

import com.example.classroom.events.ClassCreatedEvent;
import com.example.classroom.events.ClassUpdatedEvent;
import com.example.classroom.events.ClassDeletedEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class ClassroomEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public ClassroomEventProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    // 📤 Class Created
    public void sendClassCreatedEvent(ClassCreatedEvent event) {
        kafkaTemplate.send("class-created-topic", event);
        System.out.println("📤 Published ClassCreatedEvent: " + event.getClassId());
    }

    // 📤 Class Updated
    public void sendClassUpdatedEvent(ClassUpdatedEvent event) {
        kafkaTemplate.send("class-updated-topic", event);
        System.out.println("📤 Published ClassUpdatedEvent: " + event.getClassId());
    }

    // 📤 Class Deleted
    public void sendClassDeletedEvent(ClassDeletedEvent event) {
        kafkaTemplate.send("class-deleted-topic", event);
        System.out.println("📤 Published ClassDeletedEvent: " + event.getClassId());
    }
}
