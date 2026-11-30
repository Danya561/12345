package lab7_3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String x = scanner.nextLine();
        String y = scanner.nextLine();

        System.out.println(LCS.findLength(x, y));

        scanner.close();
    }
}