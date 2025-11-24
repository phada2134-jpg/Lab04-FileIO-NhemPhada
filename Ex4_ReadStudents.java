// Ex4_ReadStudents.java
import java.io.*;
import java.util.ArrayList;

class Student {
    String name, id, gender;
    public Student(String n, String i, String g) {
        name = n; id = i; gender = g;
    }
    public String toString() {
        return name + " | " + id + " | " + gender;
    }
}

public class Ex4_ReadStudents {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();
        String file = "Ex3StudentData.csv";

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            br.readLine(); // skip header
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                list.add(new Student(data[0], data[1], data[2]));
            }
        } catch (IOException e) {
            System.out.println("File not found!");
            return;
        }

        System.out.println("Students in list:");
        for (Student s : list) {
            System.out.println(s);
        }
    }
}