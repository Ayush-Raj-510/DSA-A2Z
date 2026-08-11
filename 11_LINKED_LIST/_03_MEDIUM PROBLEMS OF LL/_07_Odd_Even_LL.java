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

public class _07_Odd_Even_LL {
    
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

    public static node seperateOddEven(node head) {
        if (head == null || head.next == null) {
            return head;
        }
        node odd = head;
        node even = head.next;
        node evenhead = head.next;
        while (even != null && even.next != null) {
            odd.next = odd.next.next;
            even.next = even.next.next;

            odd = odd.next; 
            even = even.next;
        }
        odd.next = evenhead;
        return head;

    }

    public static void main(String[] args) {
        int arr[] = {10, 20, 30, 60, 10};
        node head = Array2LL(arr);
        node oddeven = seperateOddEven(head);
        print(oddeven);
    }
}
