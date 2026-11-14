package by.bseu.pp.lab09;
import java.math.BigDecimal;
public record Product(long id,String sku,String name,BigDecimal price,int quantity) {}
