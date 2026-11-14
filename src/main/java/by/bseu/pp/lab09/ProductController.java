package by.bseu.pp.lab09;
import java.util.List;
import java.net.URI;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/products")
public class ProductController {
 private final ProductService service;
 public ProductController(ProductService service){this.service=service;}
 @GetMapping public List<ProductResponse> list(){return service.list();}
 @GetMapping("/{id}") public ProductResponse get(@PathVariable long id){return service.get(id);}
 @PostMapping(consumes=MediaType.APPLICATION_JSON_VALUE)
 public ResponseEntity<ProductResponse> create(@Valid @RequestBody ProductRequest request){
  // TODO 5: service.create, статус 201, Location и DTO в теле.
  throw new UnsupportedOperationException("TODO 5");
 }
 @PutMapping(value="/{id}",consumes=MediaType.APPLICATION_JSON_VALUE)
 public ResponseEntity<ProductResponse> update(@PathVariable long id,@Valid @RequestBody ProductRequest request){
  // TODO 6: передать ID и DTO в Service, вернуть 200 и DTO.
  throw new UnsupportedOperationException("TODO 6");
 }
 @PatchMapping(value="/{id}/stock",consumes=MediaType.APPLICATION_JSON_VALUE)
 public ResponseEntity<ProductResponse> changeStock(@PathVariable long id,@Valid @RequestBody StockRequest request){
  // TODO 7: вызвать Service, вернуть 200 и DTO.
  throw new UnsupportedOperationException("TODO 7");
 }
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable long id){service.delete(id);return ResponseEntity.noContent().build();}
}
