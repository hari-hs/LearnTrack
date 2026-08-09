package com.airtribe.learntrack;

import java.util.List;
import java.util.Scanner;

import com.airtribe.learntrack.constants.AppConstants;
import com.airtribe.learntrack.constants.MenuOptions;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentService studentService = new StudentService(new StudentRepository());
    private static final CourseService courseService = new CourseService(new CourseRepository());
    private static final EnrollmentService enrollmentService =
            new EnrollmentService(studentService, courseService, new EnrollmentRepository());

    public static void main(String[] args) {
        printBanner();
        seedSampleData();
        runMainMenu();
        System.out.println(AppConstants.APP_NAME + " closed. Goodbye!");
        scanner.close();
    }

    private static void printBanner() {
        System.out.println(AppConstants.SEPARATOR);
        System.out.println(AppConstants.APP_NAME + " v" + AppConstants.APP_VERSION);
        System.out.println(AppConstants.SEPARATOR);
    }

    // ----- Main menu -----

    private static void runMainMenu() {
        boolean running = true;
        while (running) {
            printMainMenuOptions();
            int choice = readInt("Enter your choice: ");
            switch (choice) {
                case MenuOptions.STUDENT_MENU:
                    runStudentMenu();
                    break;
                case MenuOptions.COURSE_MENU:
                    runCourseMenu();
                    break;
                case MenuOptions.ENROLLMENT_MENU:
                    runEnrollmentMenu();
                    break;
                case MenuOptions.EXIT:
                    running = false;
                    break;
                default:
                    System.out.println("!! " + choice + " is not a valid option.");
            }
        }
    }

    private static void printMainMenuOptions() {
        System.out.println();
        System.out.println("=== Main Menu ===");
        System.out.println(MenuOptions.STUDENT_MENU + ". Student Menu");
        System.out.println(MenuOptions.COURSE_MENU + ". Course Menu");
        System.out.println(MenuOptions.ENROLLMENT_MENU + ". Enrollment Menu");
        System.out.println(MenuOptions.EXIT + ". Exit");
    }

    // ----- Student menu -----

    private static void runStudentMenu() {
        boolean inMenu = true;
        while (inMenu) {
            printStudentMenuOptions();
            int choice = readInt("Enter your choice: ");
            switch (choice) {
                case MenuOptions.ADD_STUDENT:
                    addStudent();
                    break;
                case MenuOptions.VIEW_STUDENTS:
                    viewAllStudents();
                    break;
                case MenuOptions.SEARCH_STUDENT_BY_ID:
                    searchStudentById();
                    break;
                case MenuOptions.SEARCH_STUDENTS_BY_BATCH:
                    searchStudentsByBatch();
                    break;
                case MenuOptions.UPDATE_STUDENT:
                    updateStudent();
                    break;
                case MenuOptions.DEACTIVATE_STUDENT:
                    deactivateStudent();
                    break;
                case MenuOptions.VIEW_STUDENT_NAMES:
                    printStudentNames();
                    break;
                case MenuOptions.BACK:
                    inMenu = false;
                    break;
                default:
                    System.out.println("!! " + choice + " is not a valid option.");
            }
        }
    }

    private static void printStudentMenuOptions() {
        System.out.println();
        System.out.println("=== Student Menu ===");
        System.out.println(MenuOptions.ADD_STUDENT + ". Add Student");
        System.out.println(MenuOptions.VIEW_STUDENTS + ". View All Students");
        System.out.println(MenuOptions.SEARCH_STUDENT_BY_ID + ". Search Student By Id");
        System.out.println(MenuOptions.SEARCH_STUDENTS_BY_BATCH + ". Search Students By Batch");
        System.out.println(MenuOptions.UPDATE_STUDENT + ". Update Student");
        System.out.println(MenuOptions.DEACTIVATE_STUDENT + ". Deactivate Student");
        System.out.println(MenuOptions.VIEW_STUDENT_NAMES + ". View Student Names");
        System.out.println(MenuOptions.BACK + ". Back to Main Menu");
    }

    private static void addStudent() {
        try {
            String firstName = readLine("First name: ");
            String lastName = readLine("Last name: ");
            String email = readLine("Email (optional): ");
            String batch = readLine("Batch (optional): ");
            Student student = studentService.addStudent(firstName, lastName, email, batch);
            System.out.println(">> Added student with id " + student.getId());
        } catch (InvalidInputException e) {
            System.out.println("!! " + e.getMessage());
        }
    }

    private static void viewAllStudents() {
        List<Student> students = studentService.listStudents();
        if (students.isEmpty()) {
            System.out.println(">> No students yet.");
            return;
        }
        for (Student student : students) {
            System.out.println(student);
        }
    }

    private static void searchStudentById() {
        try {
            int id = readInt("Student id: ");
            Student student = studentService.findStudentById(id);
            System.out.println(">> " + student);
        } catch (EntityNotFoundException e) {
            System.out.println("!! " + e.getMessage());
        }
    }

    private static void searchStudentsByBatch() {
        String batch = readLine("Batch: ");
        List<Student> students = studentService.findStudents(batch);
        if (students.isEmpty()) {
            System.out.println(">> No students found in batch " + batch + ".");
            return;
        }
        for (Student student : students) {
            System.out.println(student);
        }
    }

    private static void updateStudent() {
        try {
            int id = readInt("Student id: ");
            String firstName = readLine("New first name (blank = unchanged): ");
            String lastName = readLine("New last name (blank = unchanged): ");
            String email = readLine("New email (blank = unchanged): ");
            String batch = readLine("New batch (blank = unchanged): ");
            studentService.updateStudent(id, firstName, lastName, email, batch);
            System.out.println(">> Student " + id + " updated.");
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("!! " + e.getMessage());
        }
    }

    private static void deactivateStudent() {
        try {
            int id = readInt("Student id: ");
            studentService.deactivateStudent(id);
            System.out.println(">> Student " + id + " deactivated.");
        } catch (EntityNotFoundException e) {
            System.out.println("!! " + e.getMessage());
        }
    }

    private static void printStudentNames() {
        List<Student> students = studentService.listStudents();
        for (Student student : students) {
            System.out.println(student.getDisplayName());
        }
    }

    // ----- Course menu -----

    private static void runCourseMenu() {
        boolean inMenu = true;
        while (inMenu) {
            printCourseMenuOptions();
            int choice = readInt("Enter your choice: ");
            switch (choice) {
                case MenuOptions.ADD_COURSE:
                    addCourse();
                    break;
                case MenuOptions.VIEW_COURSES:
                    printCourses(courseService.listCourses(), "All Courses");
                    break;
                case MenuOptions.SEARCH_COURSE_BY_ID:
                    searchCourseById();
                    break;
                case MenuOptions.ACTIVATE_COURSE:
                    activateCourse();
                    break;
                case MenuOptions.DEACTIVATE_COURSE:
                    deactivateCourse();
                    break;
                case MenuOptions.BACK:
                    inMenu = false;
                    break;
                default:
                    System.out.println("!! " + choice + " is not a valid option.");
            }
        }
    }

    private static void printCourseMenuOptions() {
        System.out.println();
        System.out.println("=== Course Menu ===");
        System.out.println(MenuOptions.ADD_COURSE + ". Add Course");
        System.out.println(MenuOptions.VIEW_COURSES + ". View All Courses");
        System.out.println(MenuOptions.SEARCH_COURSE_BY_ID + ". Search Course By Id");
        System.out.println(MenuOptions.ACTIVATE_COURSE + ". Activate Course");
        System.out.println(MenuOptions.DEACTIVATE_COURSE + ". Deactivate Course");
        System.out.println(MenuOptions.BACK + ". Back to Main Menu");
    }

    private static void addCourse() {
        try {
            String name = readLine("Course name: ");
            String description = readLine("Description (optional): ");
            int weeks = readInt("Duration in weeks: ");
            Course course = courseService.addCourse(name, description, weeks);
            System.out.println(">> Added course with id " + course.getId());
        } catch (InvalidInputException e) {
            System.out.println("!! " + e.getMessage());
        }
    }

    private static void searchCourseById() {
        try {
            int id = readInt("Course id: ");
            Course course = courseService.findCourseById(id);
            System.out.println(">> " + course);
        } catch (EntityNotFoundException e) {
            System.out.println("!! " + e.getMessage());
        }
    }

    private static void activateCourse() {
        try {
            int id = readInt("Course id: ");
            courseService.activateCourse(id);
            System.out.println(">> Course " + id + " activated.");
        } catch (EntityNotFoundException e) {
            System.out.println("!! " + e.getMessage());
        }
    }

    private static void deactivateCourse() {
        try {
            int id = readInt("Course id: ");
            courseService.deactivateCourse(id);
            System.out.println(">> Course " + id + " deactivated.");
        } catch (EntityNotFoundException e) {
            System.out.println("!! " + e.getMessage());
        }
    }

    private static void printCourses(List<Course> courses, String heading) {
        System.out.println();
        System.out.println("=== " + heading + " ===");
        if (courses.isEmpty()) {
            System.out.println(">> No courses to show.");
            return;
        }
        for (Course course : courses) {
            System.out.println(course);
        }
    }

    // ----- Enrollment menu -----

    private static void runEnrollmentMenu() {
        boolean inMenu = true;
        while (inMenu) {
            printEnrollmentMenuOptions();
            int choice = readInt("Enter your choice: ");
            switch (choice) {
                case MenuOptions.ENROLL_STUDENT:
                    enrollStudent();
                    break;
                case MenuOptions.VIEW_ENROLLMENTS_BY_STUDENT:
                    viewEnrollmentsForStudent();
                    break;
                case MenuOptions.VIEW_ALL_ENROLLMENTS:
                    printEnrollments(enrollmentService.listAllEnrollments(), "All Enrollments");
                    break;
                case MenuOptions.COMPLETE_ENROLLMENT:
                    completeEnrollment();
                    break;
                case MenuOptions.CANCEL_ENROLLMENT:
                    cancelEnrollment();
                    break;
                case MenuOptions.BACK:
                    inMenu = false;
                    break;
                default:
                    System.out.println("!! " + choice + " is not a valid option.");
            }
        }
    }

    private static void printEnrollmentMenuOptions() {
        System.out.println();
        System.out.println("=== Enrollment Menu ===");
        System.out.println(MenuOptions.ENROLL_STUDENT + ". Enroll Student");
        System.out.println(MenuOptions.VIEW_ENROLLMENTS_BY_STUDENT + ". View Enrollments For A Student");
        System.out.println(MenuOptions.VIEW_ALL_ENROLLMENTS + ". View All Enrollments");
        System.out.println(MenuOptions.COMPLETE_ENROLLMENT + ". Mark Enrollment Completed");
        System.out.println(MenuOptions.CANCEL_ENROLLMENT + ". Cancel Enrollment");
        System.out.println(MenuOptions.BACK + ". Back to Main Menu");
    }

    private static void enrollStudent() {
        try {
            int studentId = readInt("Student id: ");
            int courseId = readInt("Course id: ");
            Enrollment enrollment = enrollmentService.enroll(studentId, courseId);
            System.out.println(">> Enrolled with id " + enrollment.getId());
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("!! " + e.getMessage());
        }
    }

    private static void viewEnrollmentsForStudent() {
        try {
            int studentId = readInt("Student id: ");
            List<Enrollment> enrollments = enrollmentService.listEnrollmentsForStudent(studentId);
            printEnrollments(enrollments, "Enrollments For Student " + studentId);
        } catch (EntityNotFoundException e) {
            System.out.println("!! " + e.getMessage());
        }
    }

    private static void completeEnrollment() {
        try {
            int id = readInt("Enrollment id: ");
            enrollmentService.completeEnrollment(id);
            System.out.println(">> Enrollment " + id + " marked completed.");
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("!! " + e.getMessage());
        }
    }

    private static void cancelEnrollment() {
        try {
            int id = readInt("Enrollment id: ");
            enrollmentService.cancelEnrollment(id);
            System.out.println(">> Enrollment " + id + " cancelled.");
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("!! " + e.getMessage());
        }
    }

    private static void printEnrollments(List<Enrollment> enrollments, String heading) {
        System.out.println();
        System.out.println("=== " + heading + " ===");
        if (enrollments.isEmpty()) {
            System.out.println(">> No enrollments to show.");
            return;
        }
        for (Enrollment enrollment : enrollments) {
            System.out.println(enrollment + " | Course: " + describeCourseSafely(enrollment.getCourseId()));
        }
    }

    private static String describeCourseSafely(int courseId) {
        try {
            return enrollmentService.describeCourse(courseId);
        } catch (EntityNotFoundException e) {
            return "Unknown";
        }
    }

    // ----- Input helpers -----

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("!! \"" + input + "\" is not a valid number. Please try again.");
            }
        }
    }

    // ----- Sample data -----

    private static void seedSampleData() {
        try {
            Student first = studentService.addStudent("Ada", "Lovelace", "B1");
            studentService.addStudent("Grace", "Hopper", "B1");
            studentService.addStudent("Alan", "Turing", "B2");
            Course firstCourse = courseService.addCourse("Core Java", "Java fundamentals", 8);
            courseService.addCourse("Advanced Java", "Deep dive into the JVM", 10);
            enrollmentService.enroll(first.getId(), firstCourse.getId());
        } catch (InvalidInputException | EntityNotFoundException e) {
            System.out.println("!! Failed to load sample data: " + e.getMessage());
        }
    }
}
