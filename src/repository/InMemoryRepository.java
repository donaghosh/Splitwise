package repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public abstract class InMemoryRepository<String, T> implements BaseRepository<String, T> {
    protected Map<String, T> store = new ConcurrentHashMap<>();

    public void save(T t) {
        store.put(getId(t), t);
    }

    public Optional<T> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }

    public List<T> findAll() {
        return store.values().stream().toList();
    }

    abstract String getId(T t);
}
