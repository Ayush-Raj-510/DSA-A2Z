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

public class _02_RemoveHead {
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

    public static node DeleteHead(node head) {
        if (head == null || head.next == null) {
            return null;
        }
        node prev = head;
        head = head.next;
        head.back = null;
        prev.next = null;
        return head;
    }

    public static void main(String[] args) {
        int arr[] = {12, 89, 69, 33};
        node array2dll = ArrayToDLL(arr);
        array2dll = DeleteHead(array2dll);
        print(array2dll);
    }
}
