// Ex1_LuckyNumber.java
import java.io.*;
import java.util.Random;

public class Ex1_LuckyNumber {
    public static void main(String[] args) {
        String filename = "LuckyNumber.csv";
        Random rand = new Random();

        // Step 1: Write 500 random numbers to file
        try (PrintWriter writer = new PrintWriter(filename)) {
            for (int i = 0; i < 500; i++) {
                int num = rand.nextInt(1000) + 1; // 1 to 1000
                writer.println(num);
            }
            System.out.println("500 numbers saved to " + filename);
        } catch (IOException e) {
            System.out.println("Error writing file");
        }

        // Step 2: Read and display them
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            System.out.println("\nNumbers from file:");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading file");
        }
    }
}