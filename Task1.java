package wsp6;

import java.util.ArrayList;

public class Task1 {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();
        students.add("Hari");
        students.add("Shyam");
        students.add("Ram");

        System.out.println("Students: " + students);

        students.remove("Shyam");
        System.out.println("After removal: " + students);
    }
}
