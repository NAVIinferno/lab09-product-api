package by.bseu.pp.lab09;

import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@RestControllerAdvice
public class ApiExceptionHandler {

 @ExceptionHandler(NotFoundException.class)
 public ResponseEntity<ApiError> notFound(NotFoundException ex) {
  ApiError body = new ApiError(
          HttpStatus.NOT_FOUND.value(),
          "NOT_FOUND",
          ex.getMessage(),
          Map.of()
  );
  return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
 }

 @ExceptionHandler(ConflictException.class)
 public ResponseEntity<ApiError> conflict(ConflictException ex) {
  ApiError body = new ApiError(
          HttpStatus.CONFLICT.value(),
          "CONFLICT",
          ex.getMessage(),
          Map.of()
  );
  return ResponseEntity.status(HttpStatus.CONFLICT).body(body);
 }

 @ExceptionHandler(MethodArgumentNotValidException.class)
 public ResponseEntity<ApiError> validation(MethodArgumentNotValidException ex) {
  Map<String, String> fieldErrors = new LinkedHashMap<>();
  for (FieldError error : ex.getBindingResult().getFieldErrors()) {
   fieldErrors.putIfAbsent(error.getField(), error.getDefaultMessage());
  }
  ApiError body = new ApiError(
          HttpStatus.BAD_REQUEST.value(),
          "VALIDATION_ERROR",
          "Ошибка проверки входных данных",
          fieldErrors
  );
  return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
 }

 @ExceptionHandler({MethodArgumentTypeMismatchException.class, HttpMessageNotReadableException.class})
 public ResponseEntity<ApiError> badRequest(Exception ex) {
  ApiError body = new ApiError(
          HttpStatus.BAD_REQUEST.value(),
          "BAD_REQUEST",
          "Некорректный формат запроса или параметра",
          Map.of()
  );
  return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
 }
}