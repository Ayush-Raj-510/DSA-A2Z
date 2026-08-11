import java.util.*;

public class _05_HashMap {
    public static void main(String[] args) {

        // HashMap create karna
        HashMap<Integer, String> map = new HashMap<>();

        // put() → key-value pair insert karta hai
        map.put(1, "Apple");
        map.put(2, "Banana");
        map.put(3, "Mango");
        System.out.println("put(): " + map);

        // get() → kisi key ka value return karta hai
        System.out.println("get(2): " + map.get(2));

        // containsKey() → check karta hai key exist karti hai ya nahi
        System.out.println("containsKey(3): " + map.containsKey(3));

        // containsValue() → check karta hai value exist karti hai ya nahi
        System.out.println("containsValue('Apple'): " + map.containsValue("Apple"));

        // size() → map me kitne elements hai
        System.out.println("size(): " + map.size());

        // isEmpty() → map empty hai ya nahi
        System.out.println("isEmpty(): " + map.isEmpty());

        // putIfAbsent() → agar key already present nahi hai tabhi insert karega
        map.putIfAbsent(4, "Orange");
        System.out.println("putIfAbsent(): " + map);

        // getOrDefault() → agar key nahi mile to default value return karega
        System.out.println("getOrDefault(5): " + map.getOrDefault(5, "Not Found"));

        // replace() → existing key ka value replace karta hai
        map.replace(2, "Pineapple");
        System.out.println("replace(): " + map);

        // replace(key, oldValue, newValue) → tabhi replace karega jab oldValue match kare
        map.replace(3, "Mango", "Guava");
        System.out.println("replace(old,new): " + map);

        // computeIfAbsent() → agar key nahi hai to new value generate karega
        map.computeIfAbsent(5, k -> "Grapes");
        System.out.println("computeIfAbsent(): " + map);

        // computeIfPresent() → agar key present hai tabhi update karega
        map.computeIfPresent(1, (k, v) -> "Green Apple");
        System.out.println("computeIfPresent(): " + map);

        // merge() → existing value ke saath new value combine karta hai
        map.merge(4, " Juice", (oldVal, newVal) -> oldVal + newVal);
        System.out.println("merge(): " + map);

        // keySet() → sabhi keys return karta hai
        System.out.println("keySet(): " + map.keySet());

        // values() → sabhi values return karta hai
        System.out.println("values(): " + map.values());

        // entrySet() → key-value pair set return karta hai
        System.out.println("entrySet(): " + map.entrySet());

        // entrySet() se traversal
        for (Map.Entry<Integer, String> e : map.entrySet()) {
            System.out.println("Key: " + e.getKey() + " Value: " + e.getValue());
        }

        // forEach() → lambda se iterate karne ke liye
        map.forEach((k, v) -> System.out.println("forEach -> " + k + ":" + v));

        // remove() → specific key remove karta hai
        map.remove(5);
        System.out.println("remove(): " + map);

        // clear() → map ke saare elements delete kar deta hai
        map.clear();
        System.out.println("clear(): " + map);
    }
}