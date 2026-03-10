package com.lab8.logic;

public final class PhoneValidator {
    private PhoneValidator() {
    }

    public static boolean isValid(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            return false;
        }
        if (!phone.matches("[0-9+ ]+")) {
            return false;
        }

        String normalized = phone.replace(" ", "");
        if (normalized.startsWith("+84")) {
            normalized = "0" + normalized.substring(3);
        }

        if (!normalized.startsWith("0")) {
            return false;
        }
        if (!normalized.matches("0\\d{9}")) {
            return false;
        }
        return normalized.matches("0(3|5|7|8|9)\\d{8}");
    }
}
