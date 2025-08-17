

package com.example.assesment.service;

import com.example.assesment.model.Assesment;
import com.example.assesment.model.Submission;
import com.example.assesment.repository.AssesmentRepository;
import com.example.assesment.repository.SubmissionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubmissionService {
    private final SubmissionRepository submissionRepo;
    private final AssesmentRepository assessmentRepo;

    public SubmissionService(SubmissionRepository submissionRepo, AssesmentRepository assessmentRepo) {
        this.submissionRepo = submissionRepo;
        this.assessmentRepo = assessmentRepo;
    }

    public Submission submit(Long assessmentId, Submission submission) {
        Assesment assessment = assessmentRepo.findById(assessmentId).orElseThrow();
        submission.setAssessment(assessment);
        return submissionRepo.save(submission);
    }

    public List<Submission> getSubmissions(Long assessmentId) {
        Assesment assessment = assessmentRepo.findById(assessmentId).orElseThrow();
        return assessment.getSubmissions();
    }

    public Submission gradeSubmission(Long submissionId, Integer score, String feedback) {
        return submissionRepo.findById(submissionId).map(s -> {
            s.setScore(score);
            s.setFeedback(feedback);
            return submissionRepo.save(s);
        }).orElse(null);
    }
}
