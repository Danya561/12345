package lab7_1;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        List<List<Long>> coins = new ArrayList<>();
        try (Scanner scan = new Scanner(new File("roguelike-input.csv"))) {
            while (scan.hasNextLine()) {
                String[] line = scan.nextLine().split(";");
                List<Long> row = new ArrayList<>();
                for (String value : line) {
                    row.add(Long.parseLong(value.trim()));
                }
                coins.add(row);
            }
        }

        Roguelike roguelike = new Roguelike(coins);
        String result = roguelike.getMaxCoins() + System.lineSeparator() + roguelike.getPath();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("roguelike-output.txt"))) {
            writer.write(result);
            writer.newLine();
        }
        System.out.println(result);
    }
}