package com.airtribe.learntrack.repository;

import java.util.ArrayList;
import java.util.List;

import com.airtribe.learntrack.entity.Course;

public class CourseRepository {

    private final List<Course> courses = new ArrayList<>();

    public Course save(Course course) {
        courses.add(course);
        return course;
    }

    // Returns a copy so callers cannot add/remove entries behind the repository's back.
    public List<Course> findAll() {
        return new ArrayList<>(courses);
    }

    public Course findById(int id) {
        for (Course course : courses) {
            if (course.getId() == id) {
                return course;
            }
        }
        return null;
    }

    public List<Course> findActiveCourses() {
        List<Course> result = new ArrayList<>();
        for (Course course : courses) {
            if (course.isActive()) {
                result.add(course);
            }
        }
        return result;
    }

    public boolean deleteById(int id) {
        for (Course course : courses) {
            if (course.getId() == id) {
                courses.remove(course);
                return true;
            }
        }
        return false;
    }

    public int count() {
        return courses.size();
    }
}
