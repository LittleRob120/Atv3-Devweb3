package com.autobots.automanager.util;

import java.util.regex.Pattern;

public class ValidationUtils {

    private static final String CPF_REGEX = "^(\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}|\\d{11})$";
    private static final String EMAIL_REGEX = "^[\\w-\\.]+@[\\w-]+\\.[a-zA-Z]{2,}$";

    public static boolean isValidCpf(String cpf) {
        return cpf != null && Pattern.matches(CPF_REGEX, cpf);
    }

    public static boolean isValidEmail(String email) {
        return email != null && Pattern.matches(EMAIL_REGEX, email);
    }

    public static boolean isNotEmpty(String str) {
        return str != null && !str.trim().isEmpty();
    }

    public static boolean isValidPhoneNumber(String phoneNumber) {
        // Example regex for Brazilian phone numbers
        String phoneRegex = "^\\(\\d{2}\\) \\d{5}-\\d{4}$";
        return phoneNumber != null && Pattern.matches(phoneRegex, phoneNumber);
    }
}