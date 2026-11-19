package lab4_1;
public class Node {
    int value;
    int min;
    Node next;

    Node(int value, int min, Node next) {
        this.value = value;
        this.min = min;
        this.next = next;
    }
}