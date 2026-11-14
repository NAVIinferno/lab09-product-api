package by.bseu.pp.lab09;
public class NotFoundException extends RuntimeException {
 public NotFoundException(long id){super("Товар "+id+" не найден");}
}
