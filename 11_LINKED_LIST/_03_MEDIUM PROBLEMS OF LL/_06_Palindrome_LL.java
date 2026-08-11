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

public class _06_Palindrome_LL {
    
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

    public static node ReverseLL(node head) {
        node temp = head;
        node prev = null;
        while (temp != null) {
            node front = temp.next;
            temp.next = prev;
            prev = temp;
            temp = front;
        }
        return prev;
    }

    public static boolean PalindromeLL(node head) {
        node slow = head;
        node fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        node newhead = ReverseLL(slow.next);
        node first = head;
        node second = newhead;
        while (second != null) {
            if (first.data != second.data) {
                slow.next = ReverseLL(newhead);
                return false;
            }
            first = first.next;
            second = second.next;
        }
        slow.next = ReverseLL(newhead);
        return true;
    }
    
    public static void main(String[] args) {
        int arr[] = {10, 20, 30, 20, 10};
        node head = Array2LL(arr);
        boolean palindrome = PalindromeLL(head);
        if (palindrome) {
            System.out.print("Linked List Is Palindrome");
        }
        else {
            System.out.print("Linked List Is Not A Palindrome");
        }
    }
}
