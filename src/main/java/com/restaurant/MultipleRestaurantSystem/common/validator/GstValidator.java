package com.restaurant.MultipleRestaurantSystem.common.validator;

public final class GstValidator {

    private GstValidator() {
    }

    public static boolean isValid(String gst) {

        return gst != null
                && gst.matches(
                "^[0-9]{2}[A-Z]{5}[0-9]{4}[A-Z]{1}[A-Z0-9]{3}$"
        );
    }
}
