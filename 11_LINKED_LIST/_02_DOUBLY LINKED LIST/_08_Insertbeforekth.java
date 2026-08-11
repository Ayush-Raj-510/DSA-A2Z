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

public class _08_Insertbeforekth {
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

    public static node InsertBeforeHead(node head, int x) {
        node newnode = new node(x, head, null);
        head.back = newnode;
        return newnode;
    }

    public static node InsertBeforeKthElement(node head, int k, int value) {
        if (k == 1) {
            return InsertBeforeHead(head, value);
        }
        node temp = head;
        int count = 0;
        while (temp != null) {
            count++;
            if (count == k) {
                break;
            }
            temp = temp.next;
        }
        node prev = temp.back;
        node newnode = new node(value, temp, prev);
        prev.next = newnode;
        temp.back = newnode;
        return head;
    }

    public static void main(String[] args) {
        int arr[] = {12, 89, 69, 61};
        node array2dll = ArrayToDLL(arr);
        array2dll = InsertBeforeKthElement(array2dll, 4, 23);
        print(array2dll);
    }
}
