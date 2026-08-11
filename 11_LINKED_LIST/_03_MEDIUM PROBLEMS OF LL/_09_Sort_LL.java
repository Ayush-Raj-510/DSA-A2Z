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

public class _09_Sort_LL {
    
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

    public static void print(node head) {
        node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }

    public static node sortList(node head) {
        if (head == null || head.next == null)
            return head;

        // Find middle
        node slow = head;
        node fast = head.next;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        node mid = slow.next;
        slow.next = null;

        // Recursively sort both halves
        node left = sortList(head);
        node right = sortList(mid);

        // Merge two sorted lists
        node dummy = new node(0);
        node temp = dummy;

        while (left != null && right != null) {
            if (left.data <= right.data) {
                temp.next = left;
                left = left.next;
            } else {
                temp.next = right;
                right = right.next;
            }
            temp = temp.next;
        }

        if (left != null) {
            temp.next = left;
        } else {
            temp.next = right;
        }
        return dummy.next;
    }


    public static void main(String[] args) {
        int arr[] = {10, 20, 30, 60, 10};
        node head = Array2LL(arr);
        node sort = sortList(head);
        print(sort);
    }
}
