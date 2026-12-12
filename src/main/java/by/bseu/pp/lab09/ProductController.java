package by.bseu.pp.lab09;

import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
public class ProductController {

 private final ProductService productService;

 public ProductController(ProductService productService) {
  this.productService = productService;
 }

 @GetMapping
 public List<ProductResponse> list() {
  return productService.list();
 }

 @GetMapping("/{id}")
 public ProductResponse get(@PathVariable long id) {
  return productService.get(id);
 }

 @PostMapping
 public ResponseEntity<ProductResponse> create(@Valid @RequestBody ProductRequest request) {
  ProductResponse result = productService.create(request);
  URI location = URI.create("/api/products/" + result.id());
  return ResponseEntity.created(location).body(result);
 }

 @PutMapping("/{id}")
 public ResponseEntity<ProductResponse> update(@PathVariable long id, @Valid @RequestBody ProductRequest request) {
  ProductResponse result = productService.update(id, request);
  return ResponseEntity.ok(result);
 }

 @PatchMapping("/{id}/stock")
 public ResponseEntity<ProductResponse> changeStock(@PathVariable long id, @Valid @RequestBody StockRequest request) {
  ProductResponse result = productService.changeStock(id, request.delta());
  return ResponseEntity.ok(result);
 }

 @DeleteMapping("/{id}")
 @ResponseStatus(HttpStatus.NO_CONTENT)
 public ResponseEntity<Void> delete(@PathVariable long id) {
  productService.delete(id);
  return ResponseEntity.noContent().build();
 }
}