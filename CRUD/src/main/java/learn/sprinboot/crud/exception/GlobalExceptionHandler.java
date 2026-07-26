package learn.sprinboot.crud.exception;

import jakarta.servlet.http.HttpServletRequest;
import learn.sprinboot.crud.dto.ExceptionResponseDto;
import learn.sprinboot.crud.dto.ValidationExceptionResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

import static java.util.stream.Collectors.toMap;

@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(ResourceNotFoundException.class)
  public ResponseEntity<ExceptionResponseDto> handleResourceNotFoundException(
      ResourceNotFoundException exception,
      HttpServletRequest request
  ) {
    HttpStatus status = HttpStatus.NOT_FOUND;
    ExceptionResponseDto body = buildExceptionResponse(
        status,
        "Resource Not Found: " + exception.getMessage(),
        request
    );

    return ResponseEntity.status(status).body(body);
  }

  @ExceptionHandler(DuplicateResourceException.class)
  public ResponseEntity<ExceptionResponseDto> handleDuplicateResourceException(
      DuplicateResourceException exception,
      HttpServletRequest request
  ) {
    HttpStatus status = HttpStatus.CONFLICT;
    ExceptionResponseDto body = buildExceptionResponse(
        status,
        "Duplicate Resource: " + exception.getMessage(),
        request
    );

    return ResponseEntity.status(status).body(body);
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ValidationExceptionResponseDto> handleMethodArgumentNotValidException(
      MethodArgumentNotValidException exception,
      HttpServletRequest request
  ) {
    Map<String, String> errors = exception.getFieldErrors()
        .stream()
        .collect(
            toMap(
                fieldError -> fieldError.getField(),
                fieldError -> fieldError.getDefaultMessage()
            )
        );
    HttpStatus status = HttpStatus.BAD_REQUEST;
    ValidationExceptionResponseDto body = buildValidationExceptionResponse(
        status,
        "Validation Failed",
        request,
        errors
    );

    return ResponseEntity.status(status).body(body);
  }

  @ExceptionHandler(RuntimeException.class)
  public ResponseEntity<ExceptionResponseDto> handleRuntimeException(
      RuntimeException exception,
      HttpServletRequest request
  ) {
    HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;
    ExceptionResponseDto body = buildExceptionResponse(
        status,
        "Internal Server Error: " + exception.getMessage(),
        request
    );

    return ResponseEntity.status(status).body(body);
  }

  @ExceptionHandler(Exception.class)
  public ResponseEntity<ExceptionResponseDto> handleException(
      Exception exception,
      HttpServletRequest request
  ) {
    HttpStatus status = HttpStatus.BAD_REQUEST;
    String message = exception.getMessage() == null ? "Something went wrong" : exception.getMessage();
    ExceptionResponseDto body = buildExceptionResponse(status, message, request);
    return ResponseEntity.status(status).body(body);
  }

  private ExceptionResponseDto buildExceptionResponse(HttpStatus status, String message, HttpServletRequest request) {
    ExceptionResponseDto exceptionResponseDto = new ExceptionResponseDto();
    exceptionResponseDto.setTimestamp(java.time.LocalDateTime.now());
    exceptionResponseDto.setStatusCode(status.value());
    exceptionResponseDto.setError(status.getReasonPhrase());
    exceptionResponseDto.setMessage(message);
    exceptionResponseDto.setPath(request.getRequestURI());
    return exceptionResponseDto;
  }

  private ValidationExceptionResponseDto buildValidationExceptionResponse(HttpStatus status, String message, HttpServletRequest request, Map<String, String>errors) {
    ValidationExceptionResponseDto exceptionResponseDto = new ValidationExceptionResponseDto();
    exceptionResponseDto.setTimestamp(java.time.LocalDateTime.now());
    exceptionResponseDto.setStatusCode(status.value());
    exceptionResponseDto.setError(status.getReasonPhrase());
    exceptionResponseDto.setErrors(errors);
    exceptionResponseDto.setMessage(message);
    exceptionResponseDto.setPath(request.getRequestURI());
    return exceptionResponseDto;
  }
}
