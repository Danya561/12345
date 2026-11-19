package lab4_2;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        PriorityQueueImpl queue = new PriorityQueueImpl();
        String line;
        while ((line = reader.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) {
                continue;
            }
            String[] parts = line.split("\\s+");
            switch (parts[0]) {
                case "enqueue":
                    queue.enqueue(Integer.parseInt(parts[1]));
                    break;
                case "dequeue-max":
                    queue.dequeueMax();
                    break;
                case "inc":
                    queue.increment(Long.parseLong(parts[1]), Integer.parseInt(parts[2]));
                    break;
            }
        }
    }
}