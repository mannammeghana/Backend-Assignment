
package com.example.classroom.events;

public class ClassDeletedEvent {
    private Long classId;

    public ClassDeletedEvent(Long classId) {
        this.classId = classId;
    }

    public Long getClassId() { return classId; }
}
