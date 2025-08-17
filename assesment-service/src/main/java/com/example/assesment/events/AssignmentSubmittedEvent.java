package com.example.assesment.events;

import java.time.LocalDateTime;

public class AssignmentSubmittedEvent {
    private Long assessmentId;
    private Long studentId;
    private LocalDateTime submittedAt;

    public AssignmentSubmittedEvent() {}

    public AssignmentSubmittedEvent(Long assessmentId, Long studentId, LocalDateTime submittedAt) {
        this.assessmentId = assessmentId;
        this.studentId = studentId;
        this.submittedAt = submittedAt;
    }

    public Long getAssessmentId() {
        return assessmentId;
    }

    public void setAssessmentId(Long assessmentId) {
        this.assessmentId = assessmentId;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public LocalDateTime getSubmittedAt() {
        return submittedAt;
    }

    public void setSubmittedAt(LocalDateTime submittedAt) {
        this.submittedAt = submittedAt;
    }
}
