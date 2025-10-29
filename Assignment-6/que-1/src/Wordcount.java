import java.io.*;
import java.util.*;

public class Wordcount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Choose input type:");
        System.out.println("1. Enter a line");
        System.out.println("2. Read from file");
        int choice = sc.nextInt();
        sc.nextLine();

        String text = "";

        switch (choice) {
            case 1:
                System.out.println("Enter a line of text:");
                text = sc.nextLine();
                break;

            case 2:
                System.out.println("Enter file path (e.g., C:\\\\Users\\\\Minal\\\\Desktop\\\\data.txt):");
                String filePath = sc.nextLine();
                StringBuilder sb = new StringBuilder();
                try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
                    String line;
                    while ((line = br.readLine()) != null) {
                        sb.append(line).append(" ");
                    }
                    text = sb.toString();
                } catch (IOException e) {
                    System.out.println("Error reading file: " + e.getMessage());
                    return;
                }
                break;

            default:
                System.out.println("Invalid choice!");
                return;
        }

        text = text.toLowerCase().replaceAll("[^a-z0-9\\s]", "");
        String[] words = text.split("\\s+");

        HashMap<String, Integer> wordCount = new HashMap<>();

        for (String word : words) {
            if (word.isEmpty()) continue;
            wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
        }

        System.out.println("\nWord Occurrences:");
        for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        sc.close();
    }
}

