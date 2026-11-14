package by.bseu.pp.lab09;
import java.util.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
@RestControllerAdvice
public class ApiExceptionHandler {
 @ExceptionHandler(NotFoundException.class)
 public ResponseEntity<ApiError> notFound(NotFoundException ex){
  // TODO 8: 404 NOT_FOUND, сообщение исключения, пустая fieldErrors.
  throw new UnsupportedOperationException("TODO 8");
 }
 @ExceptionHandler(ConflictException.class)
 public ResponseEntity<ApiError> conflict(ConflictException ex){
  // TODO 9: 409 CONFLICT, сообщение исключения, пустая fieldErrors.
  throw new UnsupportedOperationException("TODO 9");
 }
 @ExceptionHandler(MethodArgumentNotValidException.class)
 public ResponseEntity<ApiError> validation(MethodArgumentNotValidException ex){
  // TODO 10: 400 VALIDATION_ERROR, собрать ошибки полей; при нескольких ошибках оставить одну.
  throw new UnsupportedOperationException("TODO 10");
 }
 @ExceptionHandler({HttpMessageNotReadableException.class,MethodArgumentTypeMismatchException.class})
 public ResponseEntity<ApiError> badRequest(Exception ex){
  return ResponseEntity.badRequest().body(new ApiError(400,"BAD_REQUEST","Некорректный JSON или тип параметра",Map.of()));
 }
}
