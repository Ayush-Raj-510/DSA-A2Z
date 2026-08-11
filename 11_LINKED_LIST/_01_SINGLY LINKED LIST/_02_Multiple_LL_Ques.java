class node {
    int data;
    node next;

    node(int data1, node next1) {
        data = data1;
        next = next1;
    }

    node(int data1) {
        data = data1;
        next = null;
    }
}

public class _02_Multiple_LL_Ques {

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
    }

    // To find length of the linked list
    public static int lengthLL(node head) {
        int count = 0;
        node temp = head;
        while (temp != null) {
            temp = temp.next;
            count++;
        }
        return count;
    }

    // To find element present or not 
    public static int iselementinLL(node head,int value) {
        node temp = head;
        while (temp != null) {
            if (temp.data == value) {
                return 1;
            }
            temp = temp.next;
        }
        return 0;
    }

    public static void main(String[] args) {
        int arr[] = { 32, 20, 72, 45, 45, 89 };
        node head = Array2LL(arr);
        System.out.println("Head value: " + head.data);
        System.out.print("Traversed Linked List: ");
        TraverseLL(head);
        System.out.println();
        System.out.println("Length of the Linked list is : " + lengthLL(head));
        System.out.print(iselementinLL(head, 02));
    }
}
