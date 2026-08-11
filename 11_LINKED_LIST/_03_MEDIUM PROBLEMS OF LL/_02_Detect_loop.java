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

public class _02_Detect_loop {
    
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

    public static boolean DetectLoop(node head) {
        node slow = head;
        node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int arr[] = { 32, 20, 72, 50, 45 };
        node head = Array2LL(arr);
        boolean loop = DetectLoop(head);
        System.out.print(loop);
    }
}
