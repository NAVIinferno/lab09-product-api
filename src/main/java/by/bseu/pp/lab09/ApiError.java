package by.bseu.pp.lab09;
import java.util.Map;
public record ApiError(int status,String code,String message,Map<String,String> fieldErrors) {}
