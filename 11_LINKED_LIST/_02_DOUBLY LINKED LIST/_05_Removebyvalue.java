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

public class _05_Removebyvalue {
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

    public static node deleteByValue(node head, int x) {
        if (head == null)
            return null;

        node temp = head;

        // Case 1: Head delete
        if (head.data == x) {
            head = head.next;
            if (head != null)
                head.back = null;
            return head;
        }

        // Traverse list
        while (temp != null) {
            if (temp.data == x) {

                // Case 2: Middle or Tail delete
                if (temp.next != null)
                    temp.next.back = temp.back;

                if (temp.back != null)
                    temp.back.next = temp.next;

                break; // sirf pehla matching node delete hoga
            }
            temp = temp.next;
        }

        return head;
    }

    public static void main(String[] args) {
        int arr[] = {12, 89, 69, 61};
        node array2dll = ArrayToDLL(arr);
        array2dll = deleteByValue(array2dll, 12);
        print(array2dll);
    }
}
