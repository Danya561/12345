package lab5;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        HashMap<String, String> hashMap = new HashMapImpl<>();

        while (scan.hasNextLine()) {
            String[] line = scan.nextLine().split(" ");
            String command = line[0];

            switch (command) {
                case "put" -> {
                    String key = line[1];
                    String value = line[2];
                    hashMap.put(key, value);
                }
                case "delete" -> {
                    String key = line[1];
                    hashMap.delete(key);
                }
                case "get" -> {
                    String key = line[1];
                    System.out.println(hashMap.getValue(key));
                }
                default -> {
                    return;
                }
            }
        }
    }
}