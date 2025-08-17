

package com.example.assesment.controller;

import com.example.assesment.model.Assesment;
import com.example.assesment.model.Submission;
import com.example.assesment.service.AssesmentService;
import com.example.assesment.service.SubmissionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/assessments")
public class AssesmentController {
    private final AssesmentService assesmentService;
    private final SubmissionService submissionService;

    public AssesmentController(AssesmentService assessmentService, SubmissionService submissionService) {
        this.assesmentService = assessmentService;
        this.submissionService = submissionService;
    }

    // Assessment APIs
    @PostMapping
    public Assesment create(@RequestBody Assesment assessment) {
        return assesmentService.createAssessment(assessment);
    }

    @GetMapping
    public List<Assesment> getAll() {
        return assesmentService.getAllAssessments();
    }

    @GetMapping("/{id}")
    public Assesment getById(@PathVariable Long id) {
        return assesmentService.getAssessmentById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Assesment update(@PathVariable Long id, @RequestBody Assesment assessment) {
        return assesmentService.updateAssessment(id, assessment);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        assesmentService.deleteAssessment(id);
    }

    // Submission APIs
    @PostMapping("/{id}/submissions")
    public Submission submit(@PathVariable Long id, @RequestBody Submission submission) {
        return submissionService.submit(id, submission);
    }

    @GetMapping("/{id}/submissions")
    public List<Submission> getSubmissions(@PathVariable Long id) {
        return submissionService.getSubmissions(id);
    }

    @PutMapping("/{id}/submissions/{submissionId}/grade")
    public Submission grade(@PathVariable Long submissionId,
                            @RequestParam Integer score,
                            @RequestParam String feedback) {
        return submissionService.gradeSubmission(submissionId, score, feedback);
    }
}
