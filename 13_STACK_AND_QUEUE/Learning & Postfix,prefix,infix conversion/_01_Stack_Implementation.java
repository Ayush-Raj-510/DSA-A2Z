import java.util.Stack;
public class _01_Stack_Implementation {
    public static void main(String[] args) {
        Stack<Integer> s1 = new Stack<>();
        System.out.println(s1.isEmpty());
        s1.push(55);
        s1.push(85);
        s1.push(96);
        System.out.println(s1.size());
        s1.pop();
        s1.pop();
        System.out.println(s1.peek());
        System.out.println(s1.isEmpty());
        System.out.println(s1.size());
    }
}
