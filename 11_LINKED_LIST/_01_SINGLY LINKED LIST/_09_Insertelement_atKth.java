class node {
    int data;
    node next;

    node(int data1, node next1) {
        data = data1;
        next = next1;
    }

    node(int data2) {
        data = data2;
        next = null;
    }
}

public class _09_Insertelement_atKth {
    // Convert Array to Linked List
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
    

    // Traverse Linked List
    public static void TraverseLL(node head) {
        node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    // add or insert node at the kth position of the linked list
    public static node insertkth(node head, int value, int k) {
        if (head == null) {
            if (k == 1) {
                return new node(value);
            } else {
                return head;
            }
        }
        if (k == 1) {
            node inserthead = new node(value, head);
            return inserthead;
        }
        int count = 0;
        node temp = head;
        while (temp != null) {
            count++;
            if (count == k - 1) {
                node element = new node(value);
                element.next = temp.next;
                temp.next = element;
                break;
            }
            temp = temp.next;
        }
        return head;
    }
    

    public static void main(String[] args) {
        int arr[] = { 55, 23, 47, 96 };
        node x = Array2LL(arr);
        node insertkth = insertkth(x, 15, 1);
        TraverseLL(insertkth);
    }
}
