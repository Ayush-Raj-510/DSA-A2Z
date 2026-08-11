import java.util.*;

public class _01_ArrayList {
    public static void main(String[] args) {

        // 1. Create ArrayList
        ArrayList<Integer> list = new ArrayList<>();
        
        // 2. add(E e)
        list.add(10);
        list.add(20);
        list.add(30);
        System.out.println("After add(): " + list);

        // 3. add(index, element)
        list.add(1, 15);
        System.out.println("After add(index,element): " + list);

        // 4. addAll(Collection)
        ArrayList<Integer> list2 = new ArrayList<>();
        list2.add(40);
        list2.add(50);
        list.addAll(list2);
        System.out.println("After addAll(): " + list);

        // 5. get(index)
        System.out.println("Element at index 2: " + list.get(2));

        // 6. set(index, element)
        list.set(2, 25);
        System.out.println("After set(): " + list);

        // 7. contains()
        System.out.println("Contains 20? " + list.contains(20));

        // 8. indexOf()
        System.out.println("Index of 20: " + list.indexOf(20));

        // 9. lastIndexOf()
        list.add(20);
        System.out.println("Last index of 20: " + list.lastIndexOf(20));

        // 10. size()
        System.out.println("Size: " + list.size());

        // 11. isEmpty()
        System.out.println("Is empty? " + list.isEmpty());

        // 12. remove(index)
        list.remove(1);
        System.out.println("After remove(index): " + list);

        // 13. remove(Object)
        list.remove(Integer.valueOf(20));
        System.out.println("After remove(object): " + list);

        // 14. subList()
        List<Integer> sub = list.subList(1, 3);
        System.out.println("SubList: " + sub);

        // 15. toArray()
        Object[] arr = list.toArray();
        System.out.println("Array: " + Arrays.toString(arr));

        // 16. iterator()
        System.out.print("Iterator: ");
        Iterator<Integer> it = list.iterator();
        while(it.hasNext()){
            System.out.print(it.next() + " ");
        }
        System.out.println();

        // 17. forEach()
        System.out.print("forEach: ");
        list.forEach(x -> System.out.print(x + " "));
        System.out.println();

        // 18. sort()
        list.sort(null);
        System.out.println("Sorted: " + list);

        // 19. clear()
        list.clear();
        System.out.println("After clear(): " + list);
    }
}