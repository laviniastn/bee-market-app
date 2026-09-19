package com.usermanagement.exceptions.types;

import com.usermanagement.exceptions.enums.ErrorMessageEnum;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * @author Lavinia Stan
 */
@ResponseStatus(value = HttpStatus.BAD_REQUEST)
public class InvalidParamException extends RuntimeException {

    public InvalidParamException() {
    }

    /**
     *
     * @param message
     */
    public InvalidParamException(String message) {
        super(ErrorMessageEnum.INVALID_PARAM_MSG.getMessage(message));
    }

    /**
     *
     * @param message
     * @param cause
     */
    public InvalidParamException(String message, Throwable cause) {
        super(ErrorMessageEnum.INVALID_PARAM_MSG.getMessage(message),cause);
    }
}
