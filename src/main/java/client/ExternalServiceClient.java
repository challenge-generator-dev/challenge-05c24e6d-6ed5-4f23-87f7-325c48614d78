// TODO(reto): archivo stubbeado; implementa los cuerpos.
package client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.RestClientException;

import model.Product;
import dto.ExternalProduct;

@Component
public class ExternalServiceClient {

    private final RestTemplate restTemplate;
    private static final String EXTERNAL_SERVICE_URL = System.getenv("EXTERNAL_SERVICE_URL") != null 
            ? System.getenv("EXTERNAL_SERVICE_URL") 
            : "http://localhost:9090/api/external";

    public ExternalServiceClient() {
        this.restTemplate = new RestTemplate();
    }

    public ExternalProduct enrichProduct(Product product) {
      throw new UnsupportedOperationException("TODO(reto): enrichProduct");
    }

    public static class ExternalServiceException extends RuntimeException {
        private final String errorCode;

        public ExternalServiceException(String message) {
            super(message);
            this.errorCode = "EXT_SERVICE_ERROR";
        }

        public ExternalServiceException(String message, Throwable cause) {
            super(message, cause);
            this.errorCode = "EXT_SERVICE_ERROR";
        }

        public String getErrorCode() {
            return errorCode;
        }
    }
}