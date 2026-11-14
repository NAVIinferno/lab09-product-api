package by.bseu.pp.lab09;
import jakarta.validation.constraints.*;
public record StockRequest(@NotNull @Min(-1000000) @Max(1000000) Integer delta) {}
