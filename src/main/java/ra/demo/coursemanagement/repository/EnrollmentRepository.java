package ra.demo.coursemanagement.repository;

import org.springframework.stereotype.Repository;
import ra.demo.coursemanagement.model.entity.Enrollment;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class EnrollmentRepository {
    private final List<Enrollment> enrollments = new ArrayList<>();
    private long idCounter = 1003;

    public EnrollmentRepository() {
        enrollments.add(new Enrollment(1001L, "Sinh vien X", 101L));
        enrollments.add(new Enrollment(1002L, "Sinh vien Y", 102L));
    }

    public List<Enrollment> findAll() {
        return enrollments;
    }

    public Optional<Enrollment> findById(Long id) {
        return enrollments.stream()
                .filter(e -> e.getId().equals(id))
                .findFirst();
    }

    public Enrollment create(Enrollment enrollment) {
        enrollment.setId(idCounter++);
        enrollments.add(enrollment);
        return enrollment;
    }

    public Enrollment update(Long id, Enrollment updatedEnrollment) {
        Enrollment existing = findById(id)
                .orElseThrow(() -> new RuntimeException("Enrollment not found"));

        existing.setStudentName(updatedEnrollment.getStudentName());
        existing.setCourseId(updatedEnrollment.getCourseId());
        return existing;
    }

    public void deleteById(Long id) {
        Enrollment existing = findById(id)
                .orElseThrow(() -> new RuntimeException("Enrollment not found"));
        enrollments.remove(existing);
    }
}
