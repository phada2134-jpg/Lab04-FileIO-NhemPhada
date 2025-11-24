// File: Ex5_UpdateAndSort.java
import java.io.*;
import java.util.*;

class Student {
    String name, id, gender;
    Student(String n, String i, String g) {
        name = n; id = i; gender = g;
    }
    public String toString() {
        return name + "," + id + "," + gender;
    }
}

public class Ex5_UpdateAndSort {
    public static void main(String[] args) {
        String fileName = "Ex3StudentData.csv";
        ArrayList<Student> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        // 1. Read existing
        try {
            BufferedReader br = new BufferedReader(new FileReader(fileName));
            br.readLine(); // skip header
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                list.add(new Student(p[0], p[1], p[2]));
            }
            br.close();
        } catch (Exception e) {
            System.out.println("File not found!");
        }

        // 2. Add 3 more
        System.out.println("Add 3 more students:");
        for (int i = 0; i < 3; i++) {
            System.out.print("Name: "); String n = sc.nextLine();
            System.out.print("ID: "); String id = sc.nextLine();
            System.out.print("Gender: "); String g = sc.nextLine();
            list.add(new Student(n, id, g));
        }

        // 3. Sort by name
        for (int i = 0; i < list.size(); i++) {
            for (int j = i+1; j < list.size(); j++) {
                if (list.get(i).name.compareToIgnoreCase(list.get(j).name) > 0) {
                    Student temp = list.get(i);
                    list.set(i, list.get(j));
                    list.set(j, temp);
                }
            }
        }

        // 4. Save back
        try {
            PrintWriter pw = new PrintWriter(new FileWriter(fileName));
            pw.println("Name,ID,Gender");
            for (Student s : list) {
                pw.println(s);
            }
            pw.close();
            System.out.println("File updated and sorted!");
        } catch (IOException e) {
            System.out.println("Error saving");
        }
    }
}