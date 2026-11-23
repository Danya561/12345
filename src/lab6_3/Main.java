package lab6_3;

import java.util.Scanner;
import java.util.Locale;

public class Main {

    public static double f(double x) {
        return x * x - x + Math.sqrt(x);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double a = scanner.nextDouble();
        double left = 0.0;
        double right = 1;

        while (f(right) < a) {
            right *= 2;
        }
        double eps = 1e-8;

        while (right - left > eps) {

            double mid = (left + right) / 2;

            if (f(mid) < a) {
                left = mid;
            } else {
                right = mid;
            }
        }

        System.out.printf(Locale.US, "%.10f%n",
                (left + right) / 2);

        scanner.close();
    }
}