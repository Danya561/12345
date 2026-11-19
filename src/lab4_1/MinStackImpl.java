package lab4_1;
public class MinStackImpl implements MinStack<Integer> {
    private Node head;

    @Override
    public void push(Integer value) {
        int newMin;
        if (head == null) {
            newMin = value;
        } else {
            newMin = Math.min(value, head.min);
        }
        head = new Node(value, newMin, head);
    }

    @Override
    public Integer pop() {
        int result = head.value;
        head = head.next;
        return result;
    }

    @Override
    public Integer top() {
        return head.value;
    }

    @Override
    public Integer min() {
        return head.min;
    }
}