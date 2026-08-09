package com.airtribe.learntrack.repository;

import java.util.ArrayList;
import java.util.List;

import com.airtribe.learntrack.entity.Student;

public class StudentRepository {

    private final List<Student> students = new ArrayList<>();

    public Student save(Student student) {
        students.add(student);
        return student;
    }

    // Returns a copy so callers cannot add/remove entries behind the repository's back.
    public List<Student> findAll() {
        return new ArrayList<>(students);
    }

    public Student findById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    public List<Student> findByBatch(String batch) {
        List<Student> result = new ArrayList<>();
        for (Student student : students) {
            if (student.getBatch().equalsIgnoreCase(batch)) {
                result.add(student);
            }
        }
        return result;
    }

    public boolean deleteById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                students.remove(student);
                return true;
            }
        }
        return false;
    }

    public int count() {
        return students.size();
    }
}
