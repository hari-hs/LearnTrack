package com.airtribe.learntrack.service;

import java.util.List;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student addStudent(String firstName, String lastName, String batch) throws InvalidInputException {
        return addStudent(firstName, lastName, null, batch);
    }

    public Student addStudent(String firstName, String lastName, String email, String batch)
            throws InvalidInputException {
        String validFirstName = InputValidator.requireText(firstName, "First name");
        String validLastName = InputValidator.requireText(lastName, "Last name");
        InputValidator.validateEmail(email);
        int id = IdGenerator.getNextStudentId();
        Student student = new Student(id, validFirstName, validLastName, email, batch);
        return studentRepository.save(student);
    }

    public List<Student> listStudents() {
        return studentRepository.findAll();
    }

    public List<Student> findStudents() {
        return studentRepository.findAll();
    }

    public List<Student> findStudents(String batch) {
        return studentRepository.findByBatch(batch);
    }

    public Student findStudentById(int id) throws EntityNotFoundException {
        Student student = studentRepository.findById(id);
        if (student == null) {
            throw new EntityNotFoundException("Student", id);
        }
        return student;
    }

    public Student updateStudent(int id, String firstName, String lastName, String email, String batch)
            throws EntityNotFoundException, InvalidInputException {
        Student student = findStudentById(id);
        applyIfPresent(student, firstName, lastName, email, batch);
        return student;
    }

    // A blank argument means "leave this field unchanged".
    private void applyIfPresent(Student student, String firstName, String lastName, String email, String batch)
            throws InvalidInputException {
        if (!InputValidator.isBlank(firstName)) {
            student.setFirstName(InputValidator.requireText(firstName, "First name"));
        }
        if (!InputValidator.isBlank(lastName)) {
            student.setLastName(InputValidator.requireText(lastName, "Last name"));
        }
        if (!InputValidator.isBlank(email)) {
            InputValidator.validateEmail(email);
            student.setEmail(email);
        }
        if (!InputValidator.isBlank(batch)) {
            student.setBatch(batch);
        }
    }

    public Student deactivateStudent(int id) throws EntityNotFoundException {
        Student student = findStudentById(id);
        student.setActive(false);
        return student;
    }

    public Student activateStudent(int id) throws EntityNotFoundException {
        Student student = findStudentById(id);
        student.setActive(true);
        return student;
    }

    public void removeStudent(int id) throws EntityNotFoundException {
        boolean deleted = studentRepository.deleteById(id);
        if (!deleted) {
            throw new EntityNotFoundException("Student", id);
        }
    }

    public int getStudentCount() {
        return studentRepository.count();
    }
}
