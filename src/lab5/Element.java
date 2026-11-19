package lab5;

public class Element<V> {
    String key;
    V value;

    Element(String key, V value) {
        this.key = key;
        this.value = value;
    }
}