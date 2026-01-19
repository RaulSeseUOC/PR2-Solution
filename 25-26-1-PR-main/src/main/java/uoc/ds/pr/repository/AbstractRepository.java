package uoc.ds.pr.repository;

import uoc.ds.pr.repository.storage.Storage;

import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.BiConsumer;

public abstract class AbstractRepository<T> {

    protected final Storage<T> storage;

    public AbstractRepository(Storage<T> storage) {
        this.storage = storage;
    }

    protected T addElement(String id,
                              Function<String, T> creator,
                              BiConsumer<T, String[]> updater,
                              String... data) {
        T element = storage.get(id);
        if (element == null) {
            element = creator.apply(id);
            storage.put(id, element);
        } else {
            updater.accept(element, data);
        }

        return element;
    }

    protected T getElement(String id) {
        return storage.get(id);
    }

    protected void removeElement(String id) {
        storage.remove(id);
    }

    protected <E extends Exception> T getElementOrThrow(String id, Supplier<E> exceptionSupplier) throws E {
        T element = storage.get(id);
        if (element == null) throw exceptionSupplier.get();
        return element;
    }

    protected int numElements() {
        return storage.size();
    }
}
