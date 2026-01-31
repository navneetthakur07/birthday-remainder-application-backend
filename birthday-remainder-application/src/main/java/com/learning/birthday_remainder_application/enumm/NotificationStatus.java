package com.learning.birthday_remainder_application.enumm;

public enum NotificationStatus {
    SENT("SENT"),
    FAILED("FAILED");

    // Step 1: Create a class variable
    private final String value;

    // Step 2: Create a constructor to assign the value
    NotificationStatus(String value) {
        this.value = value;
    }

    // Step 3: Create a getter of the variable
    public String getValue() {
        return value;
    }

    // Step 4: Create a method to get Constant using value
    public static  NotificationStatus fromValue(String value) {
        if(value == null) {
            return null;
        }
        for(NotificationStatus status : NotificationStatus.values()) {
            if(status.getValue().equals(value)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Invalid NotificationStatus value: " + value);
    }

    // Step 5: Create a method to check isValid constant type
    public static Boolean isValid(String value) {
        if(value == null) {
            return null;
        }
        for(NotificationStatus status: NotificationStatus.values()) {
            if(status.getValue().equals(value)){
                return true;
            }
        }
        return false;
    }
}
