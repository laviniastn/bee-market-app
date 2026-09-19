package com.usermanagement.exceptions.types;

import com.usermanagement.exceptions.enums.ErrorMessageEnum;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * @author Lavinia Stan
 */
@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class DataNotFoundException extends RuntimeException {

    public DataNotFoundException() {
    }

    /**
     *
     * @param message
     */
    public DataNotFoundException( String message) {
        super(ErrorMessageEnum.DATA_NOT_FOUND_MSG.getMessage(message));
    }

    /**
     *
     * @param message
     * @param cause
     */
    public DataNotFoundException(String message, Throwable cause) {
        super(ErrorMessageEnum.DATA_NOT_FOUND_MSG.getMessage(message),cause);
    }

}
