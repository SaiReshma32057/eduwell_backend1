package com.eduwell.backendnew.service;

import com.eduwell.backendnew.dto.EnrollRequest;
import com.eduwell.backendnew.entity.Enrollment;
import com.eduwell.backendnew.entity.Program;
import com.eduwell.backendnew.repository.EnrollmentRepository;
import com.eduwell.backendnew.repository.ProgramRepository;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class ProgramService {

    private final ProgramRepository programRepository;
    private final EnrollmentRepository enrollmentRepository;

    public ProgramService(ProgramRepository programRepository, EnrollmentRepository enrollmentRepository) {
        this.programRepository = programRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    public void enroll(Long userId, EnrollRequest request) {
        Program program = programRepository.findById(request.getProgramId())
                .orElseThrow(() -> new IllegalArgumentException("Program not found"));

        enrollmentRepository.findByUserIdAndProgramId(userId, program.getId())
            .orElseGet(() -> enrollmentRepository.save(new Enrollment(null, userId, program.getId(), 10)));
    }

    public List<Map<String, Object>> getMyPrograms(Long userId) {
        List<Enrollment> enrollments = enrollmentRepository.findByUserId(userId);
        List<Map<String, Object>> result = new ArrayList<>();

        for (Enrollment enrollment : enrollments) {
            Program program = programRepository.findById(enrollment.getProgramId())
                    .orElse(null);
            if (program == null) {
                continue;
            }

            Map<String, Object> item = new HashMap<>();
            item.put("id", program.getId());
            item.put("title", program.getTitle());
            item.put("category", program.getCategory());
            item.put("progress", enrollment.getProgress());
            result.add(item);
        }

        return result;
    }

    public List<Program> getPrograms() {
        return programRepository.findAll();
    }
}
