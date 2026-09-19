package com.usermanagement.exceptions.enums;

/**
 * @author Lavinia Stan
 */
public enum ErrorMessageEnum {

    INVALID_PARAM_MSG("Invalid Parameters: %s"),
    DATA_NOT_FOUND_MSG("Data not found: %s"),
    INVALID_DATA_MSG("Invalid data: %s"),
    NO_USER_FOUND("No user found for email: [%]");


    private final String message;
    ErrorMessageEnum(String message) {
        this.message = message;
    }

    public String getMessage(String... messageValues) {
        return String.format(this.message, (Object[])messageValues);
    }
}
