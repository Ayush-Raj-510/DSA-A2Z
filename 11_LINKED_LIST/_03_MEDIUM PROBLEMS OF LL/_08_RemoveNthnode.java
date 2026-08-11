// 🔹 Problem: Remove Nth Node From End
// 📌 Example
// Input:
// 10 → 20 → 30 → 60 → 10
// If n = 2
// Output:
// 10 → 20 → 30 → 10
// (Removed 60)

class node {
    int data;
    node next;

    node(int data1) {
        data = data1;
        next = null;
    }

    node(int data1, node next1) {
        data = data1;
        next = next1;
    }
}

public class _08_RemoveNthnode {
    
    public static node Array2LL(int arr[]) {
        node head = new node(arr[0]);
        node mover = head;
        for (int i = 1; i < arr.length; i++) {
            node temp = new node(arr[i]);
            mover.next = temp;
            mover = temp;
        }
        return head;
    }

    public static void print(node head) {
        node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }

    public static node removenthfromend(node head, int n) {
        if (head == null) {
            return null;
        }
        node fast = head;
        node slow = head;

        // Move fast n steps ahead
        for (int i = 0; i < n; i++) {
            // If fast becomes null → remove head
            if (fast == null) {
                return head;
            }
            fast = fast.next;
        }

        // If fast is null → remove head (n == length)
        if (fast == null) {
            return head.next;
        }

        // Move both pointers
        while (fast.next != null) {
            slow = slow.next;
            fast = fast.next;
        }

        // Remove nth node
        slow.next = slow.next.next;
        return head;
    }
    

    public static void main(String[] args) {
        int arr[] = {10, 20, 30, 60, 10};
        node head = Array2LL(arr);
        System.out.println("Before remove : ");
        print(head);
        System.out.println();
        node nthnode = removenthfromend(head, 2);
        System.out.println("After remove : ");
        print(nthnode);
    }
}
