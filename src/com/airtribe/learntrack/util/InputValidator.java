package com.airtribe.learntrack.util;

import com.airtribe.learntrack.constants.AppConstants;
import com.airtribe.learntrack.exception.InvalidInputException;

public final class InputValidator {

    private static final String EMAIL_PATTERN = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

    private InputValidator() {
    }

    public static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public static String requireText(String value, String fieldName) throws InvalidInputException {
        if (isBlank(value)) {
            throw new InvalidInputException(fieldName + " cannot be empty.");
        }
        return value.trim();
    }

    public static void validateEmail(String email) throws InvalidInputException {
        if (isBlank(email)) {
            return;
        }
        if (!email.trim().matches(EMAIL_PATTERN)) {
            throw new InvalidInputException("Email format is invalid.");
        }
    }

    public static void requireCourseDuration(int durationInWeeks) throws InvalidInputException {
        if (durationInWeeks < AppConstants.MIN_COURSE_DURATION_WEEKS
                || durationInWeeks > AppConstants.MAX_COURSE_DURATION_WEEKS) {
            throw new InvalidInputException("Course duration must be between "
                    + AppConstants.MIN_COURSE_DURATION_WEEKS + " and "
                    + AppConstants.MAX_COURSE_DURATION_WEEKS + " weeks.");
        }
    }

    public static int parseInt(String value, String fieldName) throws InvalidInputException {
        if (isBlank(value)) {
            throw new InvalidInputException(fieldName + " cannot be empty.");
        }
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            throw new InvalidInputException(fieldName + " must be a whole number.");
        }
    }
}
