package Interfaces;
import java.util.Optional;

public interface Searchable<T> {

    Optional<T> searchById(int id);
}