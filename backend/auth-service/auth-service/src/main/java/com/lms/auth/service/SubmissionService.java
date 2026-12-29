
package com.lms.auth.service;

import com.lms.auth.entity.Submission;
import com.lms.auth.repository.SubmissionRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SubmissionService {

    private final SubmissionRepository submissionRepository;

    public SubmissionService(SubmissionRepository submissionRepository) {
        this.submissionRepository = submissionRepository;
    }

    public Submission submitAssignment(Submission submission) {
        return submissionRepository.save(submission);
    }

    public List<Submission> getAllSubmissions() {
        return submissionRepository.findAll();
    }
}
