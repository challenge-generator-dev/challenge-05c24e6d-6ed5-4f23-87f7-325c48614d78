// TODO(reto): archivo stubbeado; implementa los cuerpos.
package controller;

import dto.CreateProductRequest;
import model.Product;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import service.ProductService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<Product> createProduct(@Valid @RequestBody CreateProductRequest request) {
      throw new UnsupportedOperationException("TODO(reto): createProduct");
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable String id) {
      throw new UnsupportedOperationException("TODO(reto): GetMapping");
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(
            @PathVariable String id,
            @Valid @RequestBody CreateProductRequest request) {
              throw new UnsupportedOperationException("TODO(reto): PutMapping");
            }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable String id) {
      throw new UnsupportedOperationException("TODO(reto): DeleteMapping");
    }
}