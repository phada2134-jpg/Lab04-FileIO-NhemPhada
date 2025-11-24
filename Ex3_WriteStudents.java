// Ex3_WriteStudents.java
import java.io.*;
import java.util.Scanner;

public class Ex3_WriteStudents {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String file = "Ex3StudentData.csv";

        try (PrintWriter pw = new PrintWriter(file)) {
            // Write header
            pw.println("Name,ID,Gender");

            System.out.println("Enter 3 students:");
            for (int i = 0; i < 3; i++) {
                System.out.print("Name: ");
                String name = sc.nextLine();
                System.out.print("ID: ");
                String id = sc.nextLine();
                System.out.print("Gender (M/F): ");
                String gender = sc.nextLine();

                pw.println(name + "," + id + "," + gender);
            }
            System.out.println("Saved to " + file);
        } catch (IOException e) {
            System.out.println("Error!");
        }
    }
}