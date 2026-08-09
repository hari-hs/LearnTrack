package com.airtribe.learntrack.service;

import java.util.List;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.enums.CourseStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public Course addCourse(String name, int weeks) throws InvalidInputException {
        return addCourse(name, null, weeks);
    }

    public Course addCourse(String name, String description, int weeks) throws InvalidInputException {
        String validName = InputValidator.requireText(name, "Course name");
        InputValidator.requireCourseDuration(weeks);
        int id = IdGenerator.getNextCourseId();
        Course course = new Course(id, validName, description, weeks);
        return courseRepository.save(course);
    }

    public List<Course> listCourses() {
        return courseRepository.findAll();
    }

    public List<Course> listActiveCourses() {
        return courseRepository.findActiveCourses();
    }

    public Course findCourseById(int id) throws EntityNotFoundException {
        Course course = courseRepository.findById(id);
        if (course == null) {
            throw new EntityNotFoundException("Course", id);
        }
        return course;
    }

    public Course activateCourse(int id) throws EntityNotFoundException {
        Course course = findCourseById(id);
        course.setStatus(CourseStatus.ACTIVE);
        return course;
    }

    public Course deactivateCourse(int id) throws EntityNotFoundException {
        Course course = findCourseById(id);
        course.setStatus(CourseStatus.INACTIVE);
        return course;
    }

    public int getCourseCount() {
        return courseRepository.count();
    }
}
