import java.util.List;

public interface Repository<T> {

    boolean save(T entity);

    T findById(Long id);

    List<T> findAll();

    boolean update(T entity);

    boolean deleteById(Long id);
}
