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

public class _02_Rotate_LL {
    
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

    public static node RotateLL(node head, int k) {
        if (head == null || head.next == null || k == 0) {
            return head;
        }
        int len = 1;
        node tail = head;
        while (tail.next != null) {
            len++;
            tail = tail.next;
        }
        if (k % len == 0) {
            return head;
        }
        k = k % len;
        tail.next = head;
        node newLastNode = FindKthNode(head, len - k);
        head = newLastNode.next;
        newLastNode.next = null;
        return head;
    }

    public static node FindKthNode(node head, int k) {
        k = k - 1;
        while (head != null && k > 0) {
            head = head.next;
            k--;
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
    
    public static void main(String[] args) {
        int arr[] = { 32, 20, 72, 50, 45 };
        node head = Array2LL(arr);
        node rotateLL = RotateLL(head, 23);
        print(rotateLL);
    }
}
