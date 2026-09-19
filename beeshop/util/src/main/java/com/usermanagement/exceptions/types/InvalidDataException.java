package com.usermanagement.exceptions.types;

import com.usermanagement.exceptions.enums.ErrorMessageEnum;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * @author Lavinia Stan
 */
@ResponseStatus(value = HttpStatus.BAD_REQUEST)
public class InvalidDataException extends RuntimeException {

    public InvalidDataException() {
    }

    /**
     *
     * @param message
     */
    public InvalidDataException(String message) {
        super(ErrorMessageEnum.INVALID_DATA_MSG.getMessage(message));
    }

    /**
     *
     * @param message
     * @param cause
     */
    public InvalidDataException(String message, Throwable cause) {
        super(ErrorMessageEnum.INVALID_DATA_MSG.getMessage(message),cause);
    }

}
