package br.com.NoctisTI.Invecta.utils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class DateUtils {

    private static final DateTimeFormatter DEFAULT_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    /**
     * Parses a date string in the format yyyy-MM-dd.
     *
     * @param dateStr String to parse
     * @return LocalDate instance or null if invalid
     */
    public static LocalDate parseDate(String dateStr) {
        try {
            return LocalDate.parse(dateStr, DEFAULT_FORMATTER);
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    /**
     * Formats a LocalDate to yyyy-MM-dd.
     *
     * @param date LocalDate to format
     * @return Formatted date string
     */
    public static String formatDate(LocalDate date) {
        return date != null ? date.format(DEFAULT_FORMATTER) : null;
    }

    /**
     * Validates if the given string is a valid date.
     *
     * @param dateStr Date string
     * @return true if valid, false otherwise
     */
    public static boolean isValidDate(String dateStr) {
        return parseDate(dateStr) != null;
    }
}
