// TODO(reto): archivo stubbeado; implementa los cuerpos.
package exception;

import dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import service.ErrorHandlerService;

@ControllerAdvice
public class GlobalExceptionHandler {

    private final ErrorHandlerService errorHandlerService;

    public GlobalExceptionHandler(ErrorHandlerService errorHandlerService) {
        this.errorHandlerService = errorHandlerService;
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationExceptions(
            MethodArgumentNotValidException ex, WebRequest request) {
              throw new UnsupportedOperationException("TODO(reto): ExceptionHandler");
            }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleIllegalArgumentException(
            IllegalArgumentException ex, WebRequest request) {
              throw new UnsupportedOperationException("TODO(reto): ExceptionHandler");
            }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericExceptions(
            Exception ex, WebRequest request) {
              throw new UnsupportedOperationException("TODO(reto): ExceptionHandler");
            }

    private String extractPath(WebRequest request) {
      throw new UnsupportedOperationException("TODO(reto): extractPath");
    }
}