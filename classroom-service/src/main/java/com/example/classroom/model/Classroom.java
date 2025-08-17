
package com.example.classroom.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Classroom {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long courseId;
    private String title;
    private LocalDateTime scheduledTime;
    private int durationMinutes;

    public Classroom() {}

    public Classroom(Long courseId, String title, LocalDateTime scheduledTime, int durationMinutes) {
        this.courseId = courseId;
        this.title = title;
        this.scheduledTime = scheduledTime;
        this.durationMinutes = durationMinutes;
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getCourseId() { return courseId; }
    public void setCourseId(Long courseId) { this.courseId = courseId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public LocalDateTime getScheduledTime() { return scheduledTime; }
    public void setScheduledTime(LocalDateTime scheduledTime) { this.scheduledTime = scheduledTime; }

    public int getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(int durationMinutes) { this.durationMinutes = durationMinutes; }
}
