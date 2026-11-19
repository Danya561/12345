package lab4_2;
import java.util.ArrayList;
import java.util.HashMap;

public class PriorityQueueImpl implements PriorityQueue<Integer> {


    private static class Node {
        int value;
        final long op;

        Node(int value, long op) {
            this.value = value;
            this.op = op;
        }
    }

    private final ArrayList<Node> heap = new ArrayList<>();
    private final HashMap<Long, Integer> position = new HashMap<>();
    private long insertCounter = 0;

    @Override
    public void enqueue(Integer value) {
        insertCounter++;
        heap.add(new Node(value, insertCounter));
        int last = heap.size() - 1;
        position.put(insertCounter, last);
        siftUp(last);
    }

    @Override
    public Integer dequeueMax() {
        if (heap.isEmpty()) {
            System.out.println("*");
            return null;
        }
        Node top = heap.get(0);
        Node last = heap.remove(heap.size() - 1);
        position.remove(top.op);
        if (!heap.isEmpty()) {
            heap.set(0, last);
            position.put(last.op, 0);
            siftDown(0);
        }
        System.out.println(top.op + " " + top.value);
        return top.value;
    }

    @Override
    public void increment(long operation, Integer addition) {
        Integer index = position.get(operation);
        if (index == null) {
            return;
        }
        heap.get(index).value += addition;
        if (addition > 0) {
            siftUp(index);
        } else if (addition < 0) {
            siftDown(index);
        }
    }


    private void swap(int a, int b) {
        Node tmp = heap.get(a);
        heap.set(a, heap.get(b));
        heap.set(b, tmp);
        position.put(heap.get(a).op, a);
        position.put(heap.get(b).op, b);
    }


    private void siftUp(int i) {
        while (i > 0) {
            int parent = (i - 1) / 2;
            if (heap.get(i).value > heap.get(parent).value) {
                swap(i, parent);
                i = parent;
            } else {
                break;
            }
        }
    }


    private void siftDown(int i) {
        int size = heap.size();
        while (true) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            int big = i;
            if (left < size && heap.get(left).value > heap.get(big).value) {
                big = left;
            }
            if (right < size && heap.get(right).value > heap.get(big).value) {
                big = right;
            }
            if (big == i) {
                break;
            }
            swap(i, big);
            i = big;
        }
    }
}
