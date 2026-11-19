package lab5;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class HashMapImpl<V> implements HashMap<String, V> {
    private static final int TABLE_SIZE = 300007;
    private static final int A = 31;

    List<LinkedList<Element<V>>> row = new ArrayList<>(TABLE_SIZE);

    public HashMapImpl() {
        for (int i = 0; i < TABLE_SIZE; i++) {
            row.add(null);
        }
    }

    private long hashByString(String value) {
        long hash = 0;
        for (Character ch : value.toCharArray()) {
            hash = (hash * A + ch) % TABLE_SIZE;
        }
        return hash;
    }

    @Override
    public void put(String key, V value) {
        int index = (int) hashByString(key);
        if (row.get(index) == null) {
            Element<V> element = new Element<>(key, value);
            LinkedList<Element<V>> coll = new LinkedList<>();
            coll.add(element);
            row.set(index, coll);
        } else {
            for (int i = 0; i < row.get(index).size(); i++) {
                if (row.get(index).get(i).key.equals(key)) {
                    row.get(index).get(i).value = value;

                    return;
                }
            }
            Element<V> element = new Element<>(key, value);
            row.get(index).add(element);
        }
    }

    @Override
    public V getValue(String key) {
        int index = (int) hashByString(key);
        if (row.get(index) != null) {
            for (int i=0; i<row.get(index).size(); i++) {
                if (row.get(index).get(i).key.equals(key)) {
                    return row.get(index).get(i).value;
                }
            }
        }
        return null;
    }

    @Override
    public V delete(String key) {
        int index = (int) hashByString(key);
        if (row.get(index) != null) {
            for (int i=0; i<row.get(index).size(); i++) {
                if (row.get(index).get(i).key.equals(key)) {
                    V value = row.get(index).get(i).value;

                    row.get(index).remove(i);

                    return value;
                }
            }
        }
        return null;
    }
}