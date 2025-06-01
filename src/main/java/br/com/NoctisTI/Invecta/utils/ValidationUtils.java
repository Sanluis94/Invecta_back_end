package br.com.NoctisTI.Invecta.utils;

import java.util.regex.Pattern;

public class ValidationUtils {

    private static final Pattern EMAIL_PATTERN = Pattern.compile(
        "^[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,6}$",
        Pattern.CASE_INSENSITIVE
    );

    private static final Pattern CNPJ_PATTERN = Pattern.compile("\\d{14}");
    private static final Pattern CPF_PATTERN = Pattern.compile("\\d{11}");

    /**
     * Validates an email address format.
     *
     * @param email Email string to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidEmail(String email) {
        return email != null && EMAIL_PATTERN.matcher(email).matches();
    }

    /**
     * Checks whether the string is a valid CPF.
     *
     * @param cpf CPF string to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidCPF(String cpf) {
        return cpf != null && CPF_PATTERN.matcher(cpf).matches();
    }

    /**
     * Checks whether the string is a valid CNPJ.
     *
     * @param cnpj CNPJ string to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidCNPJ(String cnpj) {
        return cnpj != null && CNPJ_PATTERN.matcher(cnpj).matches();
    }
}
