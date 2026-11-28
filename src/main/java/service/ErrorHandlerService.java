// TODO(reto): archivo stubbeado; implementa los cuerpos.
package service;

import dto.ErrorResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.util.stream.Collectors;

@Service
public class ErrorHandlerService {

    public ErrorResponse buildErrorResponse(Exception ex) {
      throw new UnsupportedOperationException("TODO(reto): buildErrorResponse");
    }

    private ErrorResponse handleValidationException(MethodArgumentNotValidException ex) {
      throw new UnsupportedOperationException("TODO(reto): handleValidationException");
    }

    private ErrorResponse handleGenericException(Exception ex) {
      throw new UnsupportedOperationException("TODO(reto): handleGenericException");
    }

    public ErrorResponse buildErrorResponseForPath(Exception ex, String path) {
      throw new UnsupportedOperationException("TODO(reto): buildErrorResponseForPath");
    }
}