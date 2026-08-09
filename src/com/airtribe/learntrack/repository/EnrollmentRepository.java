package com.airtribe.learntrack.repository;

import java.util.ArrayList;
import java.util.List;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.enums.EnrollmentStatus;

public class EnrollmentRepository {

    private final List<Enrollment> enrollments = new ArrayList<>();

    public Enrollment save(Enrollment enrollment) {
        enrollments.add(enrollment);
        return enrollment;
    }

    // Returns a copy so callers cannot add/remove entries behind the repository's back.
    public List<Enrollment> findAll() {
        return new ArrayList<>(enrollments);
    }

    public Enrollment findById(int id) {
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getId() == id) {
                return enrollment;
            }
        }
        return null;
    }

    public List<Enrollment> findByStudentId(int studentId) {
        List<Enrollment> result = new ArrayList<>();
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getStudentId() == studentId) {
                result.add(enrollment);
            }
        }
        return result;
    }

    public List<Enrollment> findByCourseId(int courseId) {
        List<Enrollment> result = new ArrayList<>();
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getCourseId() == courseId) {
                result.add(enrollment);
            }
        }
        return result;
    }

    // Used to block a second active enrollment for the same student/course pair.
    public Enrollment findActiveEnrollment(int studentId, int courseId) {
        for (Enrollment enrollment : enrollments) {
            boolean sameStudent = enrollment.getStudentId() == studentId;
            boolean sameCourse = enrollment.getCourseId() == courseId;
            boolean isActive = enrollment.getStatus() == EnrollmentStatus.ACTIVE;
            if (sameStudent && sameCourse && isActive) {
                return enrollment;
            }
        }
        return null;
    }

    public int count() {
        return enrollments.size();
    }
}
