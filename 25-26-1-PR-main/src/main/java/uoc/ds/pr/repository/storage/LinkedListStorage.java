package uoc.ds.pr.repository.storage;


import edu.uoc.ds.adt.helpers.KeyValue;
import edu.uoc.ds.adt.helpers.Position;
import edu.uoc.ds.adt.sequential.LinkedList;
import edu.uoc.ds.traversal.Iterator;
import edu.uoc.ds.traversal.Traversal;
import uoc.ds.pr.util.DSArray;

public class LinkedListStorage<T> implements Storage<T> {

    private final LinkedList<KeyValue<String, T>> linkedList;

    public LinkedListStorage() {
        this(new LinkedList<>());
    }

    public LinkedListStorage(LinkedList<KeyValue<String, T>> linkedList) {
        this.linkedList = linkedList;
    }

    @Override
    public void put(String id, T element) {
        KeyValue<String, T>  keyValue = new KeyValue<>(id, element);
        linkedList.insertEnd(keyValue);
    }

    @Override
    public T get(String id) {
        Iterator<KeyValue<String, T>> it = linkedList.values();
        boolean found = false;
        KeyValue<String, T> keyValue = null;

        while (it.hasNext() && !found) {
            keyValue = it.next();
            found =  (keyValue.getKey().equals(id));
        }
        return (found? keyValue.getValue() :  null);
    }

    @Override
    public void remove(String id) {
        Traversal<KeyValue<String, T>> traversal = linkedList.positions();
        Position position = null;
        boolean found = false;

        while (traversal.hasNext() && !found) {
            position = traversal.next();
            KeyValue<String, T> keyValue = (KeyValue<String, T>) position.getElem();
            found = keyValue.getKey().equals(id);
        }
        if (found) {
            linkedList.delete(position);
        }
    }


    @Override
    public int size() {
        return linkedList.size();
    }
}