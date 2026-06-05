package com.restaurant.MultipleRestaurantSystem.common.validator;

public final class OtpValidator {

    private OtpValidator() {
    }

    public static boolean isValid(String otp) {

        return otp != null
                && otp.matches("^\\d{6}$");
    }
}