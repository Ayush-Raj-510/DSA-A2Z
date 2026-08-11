// In the Java Collection Framework, HashSet, LinkedHashSet, and TreeSet are implementations of the Set interface
// (they store unique elements only).

// HashSet       → Fastest, no order
// LinkedHashSet → Maintains insertion order
// TreeSet       → Sorted order

import java.util.*;
public class _02_HashSet {
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();

        set.add(10);
        set.add(20);
        set.add(30);

        System.out.println(set.contains(20));
        set.remove(10);

        System.out.println(set.size());
        System.out.println(set);
    }
}