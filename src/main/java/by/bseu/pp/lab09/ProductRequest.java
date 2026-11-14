package by.bseu.pp.lab09;
import java.math.BigDecimal;
import jakarta.validation.constraints.*;
// TODO 1: аннотации проверки всех полей запроса, по контракту README.
public record ProductRequest(
 String sku,
 String name,
 BigDecimal price,
 Integer quantity) {}
