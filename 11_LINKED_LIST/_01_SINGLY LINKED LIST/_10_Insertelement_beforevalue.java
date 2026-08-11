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

public class _10_Insertelement_beforevalue {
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

    // add or insert node before the value presentin the linked list
    public static node insertbeforevalue(node head, int value, int valueinll) {
        if (head == null) {
            return null;
        }
        if (head.data == valueinll) {
            node inserthead = new node(value, head);
            return inserthead;
        }
        node temp = head;
        while (temp.next != null) {
            if (temp.next.data == valueinll) {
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
        node insertkth = insertbeforevalue(x, 15, 47);
        TraverseLL(insertkth);
    }
}
