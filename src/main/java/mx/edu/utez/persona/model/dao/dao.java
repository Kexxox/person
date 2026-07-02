package mx.edu.utez.persona.model.dao;
import java.util.List;

public interface dao<T, K> {
    boolean create(T entidad);
    List<T> getAll();
    T getById(K id);
    boolean update(T entidad);
    boolean delete(K id);
}