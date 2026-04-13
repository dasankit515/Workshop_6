package wsp6;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class Task8 {

    public void setOperations() {
        TreeSet<String> names = new TreeSet<>();
        names.add("Hari");
        names.add("Shyam");
        names.add("Ram");
        names.add("Sita");
        names.add("Gita");
        System.out.println("TreeSet of names: " + names);

        Set<String> set1 = new HashSet<>();
        set1.add("Dog");
        set1.add("Cat");
        set1.add("Elephant");
        set1.add("Lion");

        Set<String> set2 = new HashSet<>();
        set2.add("Cat");
        set2.add("Giraffe");
        set2.add("Dog");
        set2.add("Monkey");

        Set<String> union = new HashSet<>(set1);
        union.addAll(set2);

        Set<String> intersection = new HashSet<>(set1);
        intersection.retainAll(set2);

        Set<String> difference = new HashSet<>(set1);
        difference.removeAll(set2);

        System.out.println("Set1: " + set1);
        System.out.println("Set2: " + set2);
        System.out.println("Union: " + union);
        System.out.println("Intersection: " + intersection);
        System.out.println("Difference: " + difference);
    }

    public static void main(String[] args) {
        Task8 t = new Task8();
        t.setOperations();
    }
}
