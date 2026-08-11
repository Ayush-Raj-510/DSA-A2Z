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
public class _08_Insert_Tail_LL {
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

    // add or insert node at the tail of the linked list
    public static node inserttail(node head, int value) {
        if (head == null) {
            return new node(value);
        }
        node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        node newnode = new node(value);
        temp.next = newnode;
        return head;
    }
    

    public static void main(String[] args) {
        int arr[] = { 55, 23, 47, 96 };
        node x = Array2LL(arr);
        node tailnodeinsert = inserttail(x, 45);
        TraverseLL(tailnodeinsert);
    }
}


