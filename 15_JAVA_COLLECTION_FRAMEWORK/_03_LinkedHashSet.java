import java.util.*;

public class _03_LinkedHashSet {
    public static void main(String[] args) {

        LinkedHashSet<Integer> set = new LinkedHashSet<>();

        set.add(5);
        set.add(1);
        set.add(9);

        System.out.println(set);
    }
}