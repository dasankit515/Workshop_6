package wsp6;

import java.util.ArrayList;

public class Task2 {
    public static void main(String[] args) {
        ArrayList<String> examinees = new ArrayList<>();
        examinees.add("Ram");
        examinees.add("Sita");
        examinees.add("Gita");
        examinees.add("Shyam");
        examinees.add("Hari");

        System.out.println("Examinees: " + examinees);

        examinees.remove("C");
        System.out.println("Updated examinees: " + examinees);
    }
}
