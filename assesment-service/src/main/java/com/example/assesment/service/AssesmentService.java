package com.example.assesment.service;

import com.example.assesment.kafka.AssessmentEventProducer;
import com.example.assesment.model.Assesment;
import com.example.assesment.repository.AssesmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AssesmentService {

    private final AssesmentRepository repository;
    private final AssessmentEventProducer eventProducer;

    public AssesmentService(AssesmentRepository repository, AssessmentEventProducer eventProducer) {
        this.repository = repository;
        this.eventProducer = eventProducer;
    }

    public Assesment createAssessment(Assesment assessment) {
        Assesment saved = repository.save(assessment);
        // 🔥 Send Kafka event
        eventProducer.sendAssessmentEvent("Created assessment with ID: " + saved.getId());
        return saved;
    }

    public List<Assesment> getAllAssessments() {
        return repository.findAll();
    }

    public Optional<Assesment> getAssessmentById(Long id) {
        return repository.findById(id);
    }

    public Assesment updateAssessment(Long id, Assesment updated) {
        return repository.findById(id).map(existing -> {
            existing.setTitle(updated.getTitle());
            existing.setDescription(updated.getDescription());
            existing.setDueDate(updated.getDueDate());
            Assesment saved = repository.save(existing);
            // 🔥 Send Kafka event
            eventProducer.sendAssessmentEvent("Updated assessment with ID: " + saved.getId());
            return saved;
        }).orElse(null);
    }

    public void deleteAssessment(Long id) {
        repository.deleteById(id);
        // 🔥 Send Kafka event
        eventProducer.sendAssessmentEvent("Deleted assessment with ID: " + id);
    }

    // ✅ New method for assignment submission event
    public void submitAssignment(Long assessmentId, String studentName) {
        // (Here you could add DB logic like storing submission details if needed)
        
        // 🔥 Send Kafka event for assignment submitted
        eventProducer.sendAssignmentEvent(
            "Student '" + studentName + "' submitted assignment for Assessment ID: " + assessmentId
        );
    }
}
