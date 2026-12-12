package by.bseu.pp.lab09;

import java.util.List;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ProductService {

 private final ProductRepository repository;

 public ProductService(ProductRepository repository) {
  this.repository = repository;
 }

 @Transactional(readOnly = true)
 public List<ProductResponse> list() {
  return repository.findAll().stream()
          .map(ProductResponse::from)
          .toList();
 }

 @Transactional(readOnly = true)
 public ProductResponse get(long id) {
  Product product = repository.findById(id)
          .orElseThrow(() -> new NotFoundException(id));
  return ProductResponse.from(product);
 }

 public ProductResponse create(ProductRequest request) {
  try {
   Product created = repository.insert(request);
   return ProductResponse.from(created);
  } catch (DuplicateKeyException ex) {
   throw new ConflictException("Товар с артикулом (SKU) уже существует");
  }
 }

 public ProductResponse update(long id, ProductRequest request) {
  try {
   boolean updated = repository.update(id, request);
   if (!updated) {
    throw new NotFoundException(id);
   }
   return get(id);
  } catch (DuplicateKeyException ex) {
   throw new ConflictException("Товар с артикулом (SKU) уже используется");
  }
 }

 public ProductResponse changeStock(long id, int delta) {
  get(id);
  if (delta == 0) {
   throw new ConflictException("Изменение остатка (delta) не должно быть равно 0");
  }
  boolean changed = repository.changeStock(id, delta);
  if (!changed) {
   throw new ConflictException("Недопустимое значение остатка товара после изменения");
  }
  return get(id);
 }

 public void delete(long id) {
  boolean deleted = repository.delete(id);
  if (!deleted) {
   throw new NotFoundException(id);
  }
 }
}