package com.usermanagement.exceptions;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import com.usermanagement.exceptions.types.DataNotFoundException;
import com.usermanagement.exceptions.types.InvalidDataException;
import com.usermanagement.exceptions.types.InvalidParamException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
// it marks This class handles exceptions globally across all controllers
@RestControllerAdvice
public class GlobalExceptionHandler {

    // It Handles exceptions of type DataNotFoundException

    public ResponseEntity handleDataNotFound(DataNotFoundException ex)
    {
        // Create a response body as a map
        Map body = new HashMap<>();

        // Add the current timestamp
        body.put("timestamp", LocalDateTime.now());

        // Add HTTP status code 404
        body.put("status", HttpStatus.NOT_FOUND.value());

        // Add error type
        body.put("error", "Data Not Found");

        // Add the exception's message
        body.put("message", ex.getMessage());

        // Return the response body with 404 status
        return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
    }

    // It Handles exceptions of type InvalidDataException

    public ResponseEntity handleInvalidData(InvalidDataException ex)
    {
        // Create a response body as a map
        Map body = new HashMap<>();

        // Add the current timestamp
        body.put("timestamp", LocalDateTime.now());

        // Add HTTP status code 404
        body.put("status", HttpStatus.BAD_REQUEST.value());

        // Add error type
        body.put("error", "Invalid Data");

        // Add the exception's message
        body.put("message", ex.getMessage());

        // Return the response body with 400 status
        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }

    // It Handles exceptions of type InvalidParamException
    public ResponseEntity handleInvalidParamException(InvalidParamException ex)
    {
        // Create a response body as a map
        Map body = new HashMap<>();

        // Add the current timestamp
        body.put("timestamp", LocalDateTime.now());

        // Add HTTP status code 400
        body.put("status", HttpStatus.BAD_REQUEST.value());

        // Add error type
        body.put("error", "Invalid Parameter");

        // Add the exception's message
        body.put("message", ex.getMessage());

        // Return the response body with 400 status
        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }
}
