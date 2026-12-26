package dev.toolkit;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
@RestControllerAdvice
public class ApiErrors {
 @ExceptionHandler(MethodArgumentNotValidException.class)
 public ResponseEntity<ProblemDetail> invalid(MethodArgumentNotValidException ex){
  var problem=ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST,"Request validation failed");
  problem.setProperty("fields",ex.getBindingResult().getFieldErrors().stream().map(e->e.getField()).distinct().toList());
  return ResponseEntity.badRequest().body(problem);
 }
}
