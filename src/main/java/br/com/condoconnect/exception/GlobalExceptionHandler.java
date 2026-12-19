package br.com.condoconnect.exception;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

/**
 * Centralizes exception handling across all REST controllers.
 *
 * Provides standardized HTTP error responses for the application.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {
	
	private static final Logger LOGGER =
	        Logger.getLogger(GlobalExceptionHandler.class.getName());
	
	/**
	 * Handles missing required request parameters.
	 *
	 * @param exception exception containing the missing parameter
	 * @return standardized HTTP 400 response
	 */
	@ExceptionHandler(MissingServletRequestParameterException.class)
	public ProblemDetail handleMissingRequestParameter(
	        MissingServletRequestParameterException exception) {

	    ProblemDetail problem = ProblemDetail.forStatusAndDetail(
	            HttpStatus.BAD_REQUEST,
	            "The required parameter '" + exception.getParameterName()
	                    + "' is missing.");

	    problem.setTitle("Missing Required Parameter");
	    problem.setProperty("code", "MISSING_PARAMETER");

	    return problem;
	}

    /**
     * Handles resource not found exceptions.
     *
     * @param exception exception containing the error details
     * @param request current web request
     * @return standardized HTTP 404 response
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ProblemDetail handleResourceNotFound(
            ResourceNotFoundException exception,
            WebRequest request) {

        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.NOT_FOUND,
                exception.getMessage());

        problem.setTitle("Resource Not Found");
        problem.setProperty("code", "RESOURCE_NOT_FOUND");

        return problem;
    }
    
    /**
     * Handles request validation errors.
     *
     * @param exception exception containing validation errors
     * @return standardized HTTP 400 response
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleValidationErrors(
            MethodArgumentNotValidException exception) {

    	Map<String, String> errors = new LinkedHashMap<>();

        exception.getBindingResult().getFieldErrors().forEach(error ->
                errors.putIfAbsent(
                        error.getField(),
                        error.getDefaultMessage()
                )
        );

        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST,
                "One or more fields have validation errors."
        );

        problem.setTitle("Validation Error");
        problem.setProperty("code", "VALIDATION_ERROR");
        problem.setProperty("errors", errors);

        return problem;
    }
    
    /**
     * Handles database integrity constraint violations.
     *
     * @param exception exception containing database integrity details
     * @return standardized HTTP 409 response
     */
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ProblemDetail handleDataIntegrityViolation(
            DataIntegrityViolationException exception) {

        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.CONFLICT,
                "A resource with the same information already exists."
        );

        problem.setTitle("Data Conflict");
        problem.setProperty("code", "DATA_CONFLICT");

        return problem;
    }
    
    /**
     * Handles malformed or unreadable request bodies.
     *
     * @param exception exception containing request parsing details
     * @return standardized HTTP 400 response
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ProblemDetail handleUnreadableMessage(
            HttpMessageNotReadableException exception) {

        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST,
                "The request body is invalid or malformed."
        );

        problem.setTitle("Invalid Request");
        problem.setProperty("code", "INVALID_REQUEST");

        return problem;
    }
    
    /**
     * Handles request parameters with incompatible types.
     *
     * @param exception exception containing parameter conversion details
     * @return standardized HTTP 400 response
     */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ProblemDetail handleTypeMismatch(
            MethodArgumentTypeMismatchException exception) {

        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST,
                "The parameter '" + exception.getName()
                        + "' has an invalid value."
        );

        problem.setTitle("Invalid Parameter");
        problem.setProperty("code", "INVALID_PARAMETER");

        return problem;
    }
    
    /**
     * Handles access denied exceptions.
     *
     * @param exception exception containing access denial details
     * @return standardized HTTP 403 response
     */
    @ExceptionHandler(AccessDeniedException.class)
    public ProblemDetail handleAccessDenied(
            AccessDeniedException exception) {

        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.FORBIDDEN,
                "You are not authorized to perform this operation."
        );

        problem.setTitle("Access Denied");
        problem.setProperty("code", "ACCESS_DENIED");

        return problem;
    }
    
    /**
     * Handles unexpected application errors.
     *
     * This handler prevents internal technical details from
     * being exposed through the API response.
     *
     * @param exception unexpected application exception
     * @return standardized HTTP 500 response
     */
    @ExceptionHandler(Exception.class)
    public ProblemDetail handleUnexpectedException(Exception exception) {

        LOGGER.log(
                Level.SEVERE,
                "Unexpected error while processing the request.",
                exception
        );

        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "An unexpected error occurred while processing the request."
        );

        problem.setTitle("Internal Server Error");
        problem.setProperty("code", "INTERNAL_SERVER_ERROR");

        return problem;
    }
}