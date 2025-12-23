public interface IdExtractor<T, ID> {
    ID getId(T entity);
}
