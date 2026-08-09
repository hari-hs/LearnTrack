package com.airtribe.learntrack.service;

import java.util.List;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.util.IdGenerator;

public class EnrollmentService {

    private final StudentService studentService;
    private final CourseService courseService;
    private final EnrollmentRepository enrollmentRepository;

    public EnrollmentService(StudentService studentService, CourseService courseService,
            EnrollmentRepository enrollmentRepository) {
        this.studentService = studentService;
        this.courseService = courseService;
        this.enrollmentRepository = enrollmentRepository;
    }

    public Enrollment enroll(int studentId, int courseId) throws EntityNotFoundException, InvalidInputException {
        Student student = studentService.findStudentById(studentId);
        Course course = courseService.findCourseById(courseId);
        requireActiveStudent(student);
        requireActiveCourse(course);
        requireNoActiveEnrollment(studentId, courseId);
        int id = IdGenerator.getNextEnrollmentId();
        Enrollment enrollment = new Enrollment(id, studentId, courseId);
        return enrollmentRepository.save(enrollment);
    }

    private void requireActiveStudent(Student student) throws InvalidInputException {
        if (!student.isActive()) {
            throw new InvalidInputException("Student " + student.getId() + " is not active.");
        }
    }

    private void requireActiveCourse(Course course) throws InvalidInputException {
        if (!course.isActive()) {
            throw new InvalidInputException("Course " + course.getId() + " is not active.");
        }
    }

    private void requireNoActiveEnrollment(int studentId, int courseId) throws InvalidInputException {
        if (enrollmentRepository.findActiveEnrollment(studentId, courseId) != null) {
            throw new InvalidInputException(
                    "Student " + studentId + " already has an active enrollment in course " + courseId + ".");
        }
    }

    public List<Enrollment> listAllEnrollments() {
        return enrollmentRepository.findAll();
    }

    public List<Enrollment> listEnrollmentsForStudent(int studentId) throws EntityNotFoundException {
        studentService.findStudentById(studentId);
        return enrollmentRepository.findByStudentId(studentId);
    }

    public List<Enrollment> listEnrollmentsForCourse(int courseId) {
        return enrollmentRepository.findByCourseId(courseId);
    }

    public Enrollment findEnrollmentById(int id) throws EntityNotFoundException {
        Enrollment enrollment = enrollmentRepository.findById(id);
        if (enrollment == null) {
            throw new EntityNotFoundException("Enrollment", id);
        }
        return enrollment;
    }

    public Enrollment completeEnrollment(int id) throws EntityNotFoundException, InvalidInputException {
        return updateStatus(id, EnrollmentStatus.COMPLETED);
    }

    public Enrollment cancelEnrollment(int id) throws EntityNotFoundException, InvalidInputException {
        return updateStatus(id, EnrollmentStatus.CANCELLED);
    }

    private Enrollment updateStatus(int id, EnrollmentStatus newStatus)
            throws EntityNotFoundException, InvalidInputException {
        Enrollment enrollment = findEnrollmentById(id);
        if (enrollment.getStatus() != EnrollmentStatus.ACTIVE) {
            throw new InvalidInputException("Enrollment " + id + " is "
                    + enrollment.getStatus().getLabel() + " and cannot be changed.");
        }
        enrollment.setStatus(newStatus);
        return enrollment;
    }

    public String describeCourse(int courseId) throws EntityNotFoundException {
        return courseService.findCourseById(courseId).getCourseName();
    }
}
