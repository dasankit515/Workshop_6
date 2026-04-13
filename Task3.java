package wsp6;

import java.util.ArrayList;
import java.util.Collections;

public class Task3 {

    public void rotateArrayList() {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        int positions = 2;
        Collections.rotate(list, positions);

        System.out.println("Rotated ArrayList:");
        for (int num : list) {
            System.out.println(num);
        }
    }

    public static void main(String[] args) {
        Task3 t = new Task3();
        t.rotateArrayList();
    }
}
