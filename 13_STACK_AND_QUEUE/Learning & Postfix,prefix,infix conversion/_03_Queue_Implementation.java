import java.util.Queue;
import java.util.ArrayDeque;

class _03_Queue_Implementation {
    public static void main(String[] args) {

        // Queue interface ka object, ArrayDeque best implementation hai
        Queue<Integer> q = new ArrayDeque<>();

        // add() → queue ke REAR me element add karta hai
        // Agar space na ho to exception throw karta hai
        q.add(10);
        q.add(20);
        q.add(30);

        // offer() → add jaisa hi hai
        // Difference: exception nahi deta, false return karta hai
        q.offer(40);

        // size() → queue me kitne elements hain
        System.out.println("Size: " + q.size()); // 4

        // peek() → FRONT element dikhata hai
        // Empty hua to null return karta hai
        System.out.println("Front element (peek): " + q.peek()); // 10

        // element() → peek jaisa hi hai
        // Difference: empty hua to exception throw karega
        System.out.println("Front element (element): " + q.element()); // 10

        // remove() → FRONT se element remove karta hai
        // Empty hua to exception throw karega
        System.out.println("Removed: " + q.remove()); // 10

        // poll() → remove jaisa hi hai
        // Difference: empty hua to null return karega
        System.out.println("Removed using poll: " + q.poll()); // 20

        // contains() → check karta hai element present hai ya nahi
        System.out.println("Contains 30? " + q.contains(30)); // true

        // isEmpty() → queue empty hai ya nahi
        System.out.println("Is queue empty? " + q.isEmpty()); // false

        // clear() → queue ke saare elements delete kar deta hai
        q.clear();

        // clear ke baad size check
        System.out.println("Size after clear: " + q.size()); // 0

        // clear ke baad poll() → null return karega
        System.out.println("Poll on empty queue: " + q.poll()); // null
    }
}
