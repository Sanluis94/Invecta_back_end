package br.com.NoctisTI.Invecta.utils;

/**
 * Utility class to simplify string manipulation and normalization.
 */
public class StringUtils {

    /**
     * Removes all non-numeric characters from a string.
     *
     * @param value Input string
     * @return Only numbers
     */
    public static String extractDigits(String value) {
        return value != null ? value.replaceAll("[^\\d]", "") : null;
    }

    /**
     * Capitalizes the first letter of each word in a string.
     *
     * @param input Input string
     * @return Capitalized version
     */
    public static String capitalizeWords(String input) {
        if (input == null || input.isBlank()) return input;

        String[] words = input.toLowerCase().split(" ");
        StringBuilder sb = new StringBuilder();

        for (String word : words) {
            if (!word.isBlank()) {
                sb.append(Character.toUpperCase(word.charAt(0)))
                  .append(word.substring(1)).append(" ");
            }
        }

        return sb.toString().trim();
    }

    /**
     * Trims a string and returns null if empty.
     *
     * @param value Input string
     * @return Trimmed string or null
     */
    public static String nullIfEmpty(String value) {
        if (value == null) return null;
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
}
