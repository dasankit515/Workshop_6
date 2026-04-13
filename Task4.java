package wsp6;

import java.util.LinkedList;
import java.util.Collections;

public class Task4 {

    public void manageColors() {
        LinkedList<String> colors = new LinkedList<>();

        colors.add("Red");
        colors.add("Blue");
        colors.add("Green");
        colors.add("Yellow");
        colors.add("Orange");

        System.out.println("Original LinkedList of colors:");
        for (String color : colors) {
            System.out.println(color);
        }

        if (colors.contains("Red")) {
            System.out.println("Red exists in the LinkedList.");
        } else {
            System.out.println("Red does not exist in the LinkedList.");
        }

        Collections.shuffle(colors);
        System.out.println("Shuffled LinkedList of colors:");
        for (String color : colors) {
            System.out.println(color);
        }

        Collections.sort(colors);
        System.out.println("LinkedList in ascending order:");
        for (String color : colors) {
            System.out.println(color);
        }
    }

    public static void main(String[] args) {
        Task4 t = new Task4();
        t.manageColors();
    }
}
