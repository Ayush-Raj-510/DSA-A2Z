class node {
    int data;
    node next;
    node back;

    node(int data1, node next1, node back1) {
        data = data1;
        next = next1;
        back = back1;
    }

    node(int data1) {
        data = data1;
        next = null;
        back = null;
    }
}

public class _09_ReverseDLL {
     public static node ArrayToDLL(int arr[]) {
        node head = new node(arr[0]);
        node prev = head;

        for (int i = 1; i < arr.length; i++) {
            node temp = new node(arr[i], null, prev);
            prev.next = temp;
            prev = temp;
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

    public static node ReverseDLL(node head) {
        if (head == null || head.next == null) {
            return head;
        }
        node last = null;
        node currentNode = head;
        node newHead = null;
        while (currentNode != null) {
            newHead = currentNode;   // ✅ track last valid node

            last = currentNode.next;
            currentNode.next = currentNode.back;
            currentNode.back = last;

            currentNode = currentNode.back;
        }
        return newHead;
    }

    public static void main(String[] args) {
        int arr[] = {12, 89, 69, 61};
        node array2dll = ArrayToDLL(arr);
        System.out.print("Doubly Linked List Before Reverse : ");
        print(array2dll);
        System.out.println();
        array2dll = ReverseDLL(array2dll);
        System.out.print("Doubly Linked List After Reverse : ");
        print(array2dll);
    }
}
