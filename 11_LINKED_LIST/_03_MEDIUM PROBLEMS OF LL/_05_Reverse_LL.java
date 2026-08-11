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

public class _05_Reverse_LL {
    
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

    public static void print(node head) {
        node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }
    
    public static void main(String[] args) {
        int arr[] = { 32, 20, 72, 50, 45 };
        node head = Array2LL(arr);
        System.out.println("Before Reverse : ");
        print(head);
        System.out.println();
        System.out.println("After Reverse : ");
        node rll = ReverseLL(head);
        print(rll);
    }
}
