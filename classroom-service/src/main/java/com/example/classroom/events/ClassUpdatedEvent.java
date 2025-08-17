
package com.example.classroom.events;

public class ClassUpdatedEvent {
    private Long classId;
    private String title;

    public ClassUpdatedEvent(Long classId, String title) {
        this.classId = classId;
        this.title = title;
    }

    public Long getClassId() { return classId; }
    public String getTitle() { return title; }
}
