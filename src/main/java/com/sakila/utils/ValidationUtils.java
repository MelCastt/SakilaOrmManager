/**
 * Copyright (c) 2026 Melany Castillo Guzman. Todos los derechos reservados.
 * Proyecto Final INF514 - Programacion II Java (UASD).
 */


package com.sakila.utils;

import java.util.regex.Pattern;


public final class ValidationUtils {

    private static final Pattern NAME_PATTERN =
            Pattern.compile("^[A-Za-zÁÉÍÓÚáéíóúÑñ\\s'-]{2,45}$");
    private static final Pattern TITLE_PATTERN =
            Pattern.compile("^[\\p{L}\\p{N}\\s.,:;!?'()\\-]{2,128}$");
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    private static final Pattern DATE_ISO_PATTERN =
            Pattern.compile("^\\d{4}-\\d{2}-\\d{2}$");
    private static final Pattern CEDULA_RD_PATTERN =
            Pattern.compile("^\\d{3}-?\\d{7}-?\\d{1}$");
    private static final Pattern SSN_PATTERN =
            Pattern.compile("^\\d{3}-\\d{2}-\\d{4}$");
    private static final Pattern PHONE_PATTERN =
            Pattern.compile("^\\+?1?[-.\\s]?\\(?\\d{3}\\)?[-.\\s]?\\d{3}[-.\\s]?\\d{4}$");


    private ValidationUtils() {
    }


    public static boolean isValidPersonName(String value) {
        return value != null && NAME_PATTERN.matcher(value.trim()).matches();
    }


    public static boolean isValidTitle(String value) {
        return value != null && TITLE_PATTERN.matcher(value.trim()).matches();
    }

 
    public static boolean isValidEmail(String email) {
        return email != null && EMAIL_PATTERN.matcher(email.trim()).matches();
    }


    public static boolean isValidDateIso(String date) {
        return date != null && DATE_ISO_PATTERN.matcher(date.trim()).matches();
    }


    public static boolean isValidCedula(String cedula) {
        return cedula != null && CEDULA_RD_PATTERN.matcher(cedula.trim()).matches();
    }


    public static boolean isValidSsn(String ssn) {
        return ssn != null && SSN_PATTERN.matcher(ssn.trim()).matches();
    }

  
    public static boolean isValidPhone(String phone) {
        return phone != null && PHONE_PATTERN.matcher(phone.trim()).matches();
    }


    public static boolean isPositiveInt(int number) {
        return number > 0;
    }

  
    public static boolean isValidReleaseYear(Integer year) {
        if (year == null) {
            return true;
        }
        return year >= 1888 && year <= 2027;
    }
}
