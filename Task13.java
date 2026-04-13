package wsp6;

import java.util.ArrayList;
import java.util.Collections;

public class Task13{

    public void sortColors() {
        ArrayList<String> colors = new ArrayList<>();
        colors.add("Red");
        colors.add("Blue");
        colors.add("Green");
        colors.add("Yellow");
        colors.add("Orange");

        Collections.sort(colors);
        System.out.println("Colors ascending: " + colors);

        Collections.sort(colors, Collections.reverseOrder());
        System.out.println("Colors descending: " + colors);
    }

    public static void main(String[] args) {
        Task13 t = new Task13();
        t.sortColors();
    }
}
