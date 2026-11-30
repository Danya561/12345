package lab7_2;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("lis-input.txt"));
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        sc.close();

        int[] lis = LisSolver.findLis(a);

        StringBuilder line = new StringBuilder();
        for (int i = 0; i < lis.length; i++) {
            if (i > 0) {
                line.append(' ');
            }
            line.append(lis[i]);
        }

        PrintWriter out = new PrintWriter("lis-output.txt");
        out.println(lis.length);
        out.println(line);
        out.close();
    }
}
