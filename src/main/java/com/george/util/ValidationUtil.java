package com.george.util;

public class ValidationUtil {

    private ValidationUtil() {} // prevent object creation

    public static boolean isValidEmail(String email) {
        if(email != null && email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")){
            return true;
        }
        else {
            return false;
        }
    }

    public static boolean isValidMobile(String mobile) {
        return mobile != null &&
                mobile.matches("^(98|97|96)\\d{8}$");
    }
    public static String normalize(String s){
        return s == null ? "" : s.trim();
    }
}