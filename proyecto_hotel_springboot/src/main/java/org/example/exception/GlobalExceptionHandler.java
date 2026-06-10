package org.example.exception; import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestControllerAdvice public class GlobalExceptionHandler{
 @ExceptionHandler(ResourceNotFoundException.class) public ResponseEntity<Map<String,Object>> notFound(RuntimeException e){return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error",e.getMessage()));}
 @ExceptionHandler(BusinessException.class) public ResponseEntity<Map<String,Object>> business(RuntimeException e){return ResponseEntity.badRequest().body(Map.of("error",e.getMessage()));}
}
