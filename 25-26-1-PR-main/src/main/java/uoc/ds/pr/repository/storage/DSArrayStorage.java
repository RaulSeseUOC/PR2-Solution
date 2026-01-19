package uoc.ds.pr.repository.storage;

import uoc.ds.pr.util.DSArray;

public class DSArrayStorage<T> implements Storage<T> {

    private final DSArray<T> dsArray;

    public DSArrayStorage(int maxElements) {
        this.dsArray = new DSArray<>(maxElements);
    }

    @Override
    public void put(String id, T element) {
        dsArray.put(id, element);
    }

    @Override
    public T get(String id) {
        return dsArray.get(id);
    }

    @Override
    public void remove(String id) {
        dsArray.delete(id);
    }

    @Override
    public int size() {
        return dsArray.size();
    }
}
