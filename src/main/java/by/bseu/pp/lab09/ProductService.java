package by.bseu.pp.lab09;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.dao.DuplicateKeyException;
@Service
@Transactional
public class ProductService {
 private final ProductRepository repository;
 public ProductService(ProductRepository repository){this.repository=repository;}
 @Transactional(readOnly=true)
 public List<ProductResponse> list(){return repository.findAll().stream().map(ProductResponse::from).toList();}
 @Transactional(readOnly=true)
 public ProductResponse get(long id){return ProductResponse.from(repository.findById(id).orElseThrow(()->new NotFoundException(id)));}
 public ProductResponse create(ProductRequest request){
  // TODO 2: вставить товар; повтор SKU преобразовать в ConflictException.
  throw new UnsupportedOperationException("TODO 2");
 }
 public ProductResponse update(long id,ProductRequest request){
  // TODO 3: заменить все поля существующего товара; 404 при отсутствии, 409 при повторе SKU.
  throw new UnsupportedOperationException("TODO 3");
 }
 public ProductResponse changeStock(long id,StockRequest request){
  // TODO 4: товар должен существовать; delta != 0; итог 0..1000000, иначе ConflictException.
  throw new UnsupportedOperationException("TODO 4");
 }
 public void delete(long id){if(!repository.delete(id))throw new NotFoundException(id);}
}
