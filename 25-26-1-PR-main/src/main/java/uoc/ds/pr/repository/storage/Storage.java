package uoc.ds.pr.repository.storage;

public interface Storage<T> {
    void put(String id, T element);
    T get(String id);
    void remove(String id);
    int size();
}
