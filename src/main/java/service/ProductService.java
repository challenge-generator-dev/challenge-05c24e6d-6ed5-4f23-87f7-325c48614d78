// TODO(reto): archivo stubbeado; implementa los cuerpos.
package service;

import dto.CreateProductRequest;
import model.Product;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    public Product createProduct(CreateProductRequest request) {
      throw new UnsupportedOperationException("TODO(reto): createProduct");
    }

    public Product getProduct(String id) {
      throw new UnsupportedOperationException("TODO(reto): getProduct");
    }

    public Product updateProduct(String id, CreateProductRequest request) {
      throw new UnsupportedOperationException("TODO(reto): updateProduct");
    }

    public void deleteProduct(String id) {
      throw new UnsupportedOperationException("TODO(reto): deleteProduct");
    }
}