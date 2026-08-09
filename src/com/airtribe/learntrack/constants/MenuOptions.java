package com.airtribe.learntrack.constants;

public final class MenuOptions {

    private MenuOptions() {
    }

    public static final int BACK = 0;

    // Main menu
    public static final int STUDENT_MENU = 1;
    public static final int COURSE_MENU = 2;
    public static final int ENROLLMENT_MENU = 3;
    public static final int EXIT = 4;

    // Student submenu
    public static final int ADD_STUDENT = 1;
    public static final int VIEW_STUDENTS = 2;
    public static final int SEARCH_STUDENT_BY_ID = 3;
    public static final int SEARCH_STUDENTS_BY_BATCH = 4;
    public static final int UPDATE_STUDENT = 5;
    public static final int DEACTIVATE_STUDENT = 6;
    public static final int VIEW_STUDENT_NAMES = 7;

    // Course submenu
    public static final int ADD_COURSE = 1;
    public static final int VIEW_COURSES = 2;
    public static final int SEARCH_COURSE_BY_ID = 3;
    public static final int ACTIVATE_COURSE = 4;
    public static final int DEACTIVATE_COURSE = 5;

    // Enrollment submenu
    public static final int ENROLL_STUDENT = 1;
    public static final int VIEW_ENROLLMENTS_BY_STUDENT = 2;
    public static final int VIEW_ALL_ENROLLMENTS = 3;
    public static final int COMPLETE_ENROLLMENT = 4;
    public static final int CANCEL_ENROLLMENT = 5;
}
