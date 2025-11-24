// File name: Bonus_Group3.java
import java.io.*;

class Member implements Serializable {
    String name;
    String id;
    String gender;

    Member(String n, String i, String g) {
        name = n;
        id = i;
        gender = g;
    }

    public String toString() {
        return name + "," + id + "," + gender;
    }
}

public class Bonus_Group3 {
    public static void main(String[] args) {

        // YOUR GROUP 3 - already typed for you
        Member[] group3 = {
            new Member("CHHENG SOKUNTHEARY", "G3-01", "Female"),
            new Member("DARA PANHASETH",      "G3-02", "Male"),
            new Member("THAI MONIKA",         "G3-03", "Female"),
            new Member("NIEM PHADA",          "G3-04", "Male"),
            new Member("HEN CHHORDAVATTEY",  "G3-05", "Female")
        };

        // 1. Save (Serialize) to file
        try {
            FileOutputStream f = new FileOutputStream("Group3_Data.ser");
            ObjectOutputStream out = new ObjectOutputStream(f);
            out.writeObject(group3);
            out.close();
            System.out.println("Group 3 saved to file!");
        } catch (Exception e) {
            System.out.println("Error saving");
        }

        // 2. Read back (Deserialize) from file
        try {
            FileInputStream f = new FileInputStream("Group3_Data.ser");
            ObjectInputStream in = new ObjectInputStream(f);
            Member[] team = (Member[]) in.readObject();
            in.close();

            System.out.println("\nYour Group 3 members:");
            System.out.println("Name,ID,Gender");
            for (Member m : team) {
                System.out.println(m);
            }

        } catch (Exception e) {
            System.out.println("Run the program once to create the file first!");
        }
    }
}