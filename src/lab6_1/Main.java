package lab6_1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int count = scanner.nextInt();
        int[] numbers = new int[count];
        for (int i = 0; i < count; i++) {
            numbers[i] = scanner.nextInt();
        }

        SearchNum search = new SearchNum(numbers);

        int queryCount = scanner.nextInt();
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < queryCount; i++) {
            if (i > 0) {
                result.append(' ');
            }
            result.append(search.findClosest(scanner.nextInt()));
        }

        System.out.println(result);
    }
}
