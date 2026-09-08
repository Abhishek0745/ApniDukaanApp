package in.scalive.ApniDukaan.exception;


import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import org.springframework.security.core.AuthenticationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {
	 @ExceptionHandler(ResourceNotFoundException.class)
     public ResponseEntity<ErrorResponse> handleResourceNotFoundException(ResourceNotFoundException ex,HttpServletRequest request){
    	 ErrorResponse error=ErrorResponse.builder()
    	 .timeStamp(LocalDateTime.now())
    	 .status(HttpStatus.NOT_FOUND.value())
    	 .error("Not Found")
    	 .message(ex.getMessage())
    	 .path(request.getRequestURI())
    	 .build();
    	 return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
     }
	 @ExceptionHandler(DuplicateResourceException.class)
     public ResponseEntity<ErrorResponse> handleDuplicateResourceException(DuplicateResourceException ex,HttpServletRequest request){
    	 ErrorResponse error=ErrorResponse.builder()
    	 .timeStamp(LocalDateTime.now())
    	 .status(HttpStatus.CONFLICT.value())
    	 .error("Conflict")
    	 .message(ex.getMessage())
    	 .path(request.getRequestURI())
    	 .build();
    	 return new ResponseEntity<>(error,HttpStatus.CONFLICT);
     }
	 @ExceptionHandler(InsufficientStockException.class)
     public ResponseEntity<ErrorResponse> handleInsufficientStockException(InsufficientStockException ex,HttpServletRequest request){
    	 ErrorResponse error=ErrorResponse.builder()
    	 .timeStamp(LocalDateTime.now())
    	 .status(HttpStatus.BAD_REQUEST.value())
    	 .error("Insufficient Stock")
    	 .message(ex.getMessage())
    	 .path(request.getRequestURI())
    	 .build();
    	 return new ResponseEntity<>(error,HttpStatus.BAD_REQUEST);
     }
	 @ExceptionHandler(EmptyCartException.class)
     public ResponseEntity<ErrorResponse> handleEmptyCartException(EmptyCartException ex,HttpServletRequest request){
    	 ErrorResponse error=ErrorResponse.builder()
    	 .timeStamp(LocalDateTime.now())
    	 .status(HttpStatus.BAD_REQUEST.value())
    	 .error("Empty Cart")
    	 .message(ex.getMessage())
    	 .path(request.getRequestURI())
    	 .build();
    	 return new ResponseEntity<>(error,HttpStatus.BAD_REQUEST);
     }
	 @ExceptionHandler(AuthenticationException.class)
	 public ResponseEntity<ErrorResponse> handleAuthenticationException(AuthenticationException ex, HttpServletRequest request) {
	     ErrorResponse error = ErrorResponse.builder()
	         .timeStamp(LocalDateTime.now())
	         .status(HttpStatus.UNAUTHORIZED.value())
	         .error("Unauthorized")
	         .message("Invalid email or password")
	         .path(request.getRequestURI())
	         .build();
	     return new ResponseEntity<>(error, HttpStatus.UNAUTHORIZED);
	 }
	 @ExceptionHandler(InvalidOperationException.class)
     public ResponseEntity<ErrorResponse> handleInvalidOperationException(InvalidOperationException ex,HttpServletRequest request){
    	 ErrorResponse error=ErrorResponse.builder()
    	 .timeStamp(LocalDateTime.now())
    	 .status(HttpStatus.BAD_REQUEST.value())
    	 .error("Invalid Operation")
    	 .message(ex.getMessage())
    	 .path(request.getRequestURI())
    	 .build();
    	 return new ResponseEntity<>(error,HttpStatus.BAD_REQUEST);
     }
	 @ExceptionHandler(MethodArgumentNotValidException.class)
     public ResponseEntity<ErrorResponse> handleValdationException(MethodArgumentNotValidException ex,HttpServletRequest request){
    	 Map<String, String> validationErrors=new HashMap<>();
    	 for(FieldError error:ex.getBindingResult().getFieldErrors()) {
    		 validationErrors.put(error.getField(),error.getDefaultMessage());
    	 }
		 ErrorResponse error=ErrorResponse.builder()
    	 .timeStamp(LocalDateTime.now())
    	 .status(HttpStatus.BAD_REQUEST.value())
    	 .error("Validation Failed")
    	 .message("Input Validation Failed. Please check the error")
    	 .validationErrors(validationErrors)
    	 .path(request.getRequestURI())
    	 .build();
    	 return new ResponseEntity<>(error,HttpStatus.BAD_REQUEST);
     }
}

