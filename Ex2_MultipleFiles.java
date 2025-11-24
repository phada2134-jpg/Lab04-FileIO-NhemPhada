// Ex2_MultipleFiles.java
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Ex2_MultipleFiles {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of files (n): ");
        int n = sc.nextInt();

        String folderName = "Ex2LuckyNumber";
        new File(folderName).mkdir(); // create folder

        // Step 1: Create n files with random numbers
        for (int i = 1; i <= n; i++) {
            String file = folderName + "/file" + i + ".csv";
            try (PrintWriter pw = new PrintWriter(file)) {
                for (int j = 0; j < 20; j++) { // 20 numbers per file
                    int num = (int)(Math.random() * 100) + 1;
                    pw.println(num);
                }
            } catch (IOException e) {
                System.out.println("Error creating file " + file);
            }
        }
        System.out.println(n + " files created in " + folderName);

        // Step 2: Read all numbers into ArrayList
        ArrayList<Integer> allNumbers = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            String file = folderName + "/file" + i + ".csv";
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = br.readLine()) != null) {
                    allNumbers.add(Integer.parseInt(line.trim()));
                }
            } catch (IOException e) {
                System.out.println("Error reading " + file);
            }
        }

        // Step 3: Find max and min
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        for (int num : allNumbers) {
            if (num > max) max = num;
            if (num < min) min = num;
        }

        System.out.println("Total numbers: " + allNumbers.size());
        System.out.println("Maximum number: " + max);
        System.out.println("Minimum number: " + min);
    }
}