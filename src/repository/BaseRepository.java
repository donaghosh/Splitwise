package repository;

public interface BaseRepository<String, T> {
    void save(T t);
    Object findById(String id);
    Object findAll();
}
