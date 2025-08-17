package com.example.classroom.service;

import com.example.classroom.events.ClassCreatedEvent;
import com.example.classroom.events.ClassUpdatedEvent;
import com.example.classroom.events.ClassDeletedEvent;
import com.example.classroom.kafka.ClassroomEventProducer;
import com.example.classroom.model.Classroom;
import com.example.classroom.repository.ClassroomRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClassroomService {

    private final ClassroomRepository repository;
    private final ClassroomEventProducer eventProducer;

    public ClassroomService(ClassroomRepository repository, ClassroomEventProducer eventProducer) {
        this.repository = repository;
        this.eventProducer = eventProducer;
    }

    public Classroom createClassroom(Classroom classroom) {
        Classroom saved = repository.save(classroom);

        // 🔥 Publish "Class Created" event
        ClassCreatedEvent event = new ClassCreatedEvent(saved.getId(), saved.getTitle());
        eventProducer.sendClassCreatedEvent(event);

        return saved;
    }

    public List<Classroom> getAllClassrooms() {
        return repository.findAll();
    }

    public Optional<Classroom> getClassroomById(Long id) {
        return repository.findById(id);
    }

    public Classroom updateClassroom(Long id, Classroom updated) {
        return repository.findById(id).map(existing -> {
            existing.setCourseId(updated.getCourseId());
            existing.setTitle(updated.getTitle());  // ✅ using title
            existing.setScheduledTime(updated.getScheduledTime());
            existing.setDurationMinutes(updated.getDurationMinutes());

            Classroom saved = repository.save(existing);

            // 🔥 Publish "Class Updated" event
            eventProducer.sendClassUpdatedEvent(
            	    new ClassUpdatedEvent(saved.getId(), saved.getTitle())
            	);
         

            return saved;
        }).orElseThrow(() -> new RuntimeException("Classroom not found with ID: " + id));
    }
 
    

    public void deleteClassroom(Long id) {
        repository.deleteById(id);

        // 🔥 Publish "Class Deleted" event
        eventProducer.sendClassDeletedEvent(
        	    new ClassDeletedEvent(id)
        	);
    }
}
