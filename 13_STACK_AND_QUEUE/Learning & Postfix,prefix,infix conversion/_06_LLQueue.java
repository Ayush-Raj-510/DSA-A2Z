class node {
    node next;
    int data;

    node(int data) {
        this.data = data;
        this.next = null;
    }
}

class queue {
    node front;
    node rear;
    int size;

    queue() {
        front = null;
        rear = null;
        size = 0;
    }

    void push(int x) {
        node newnode = new node(x);
        if (rear == null) {
            front = rear = newnode;
            size = size + 1;
            return;
        }
        rear.next = newnode;
        rear = newnode;
        size = size + 1;
    }

    int pop() {
        if (rear == null) {
            System.out.print("Queue is empty");
            return -1;
        }
        size = size - 1;
        int value = front.data;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        return value;

    }


    int peek() {
        if (rear == null) {
            System.out.print("Queue is empty");
            return -1;
        }
        return front.data;
    }

    boolean queueEmpty() {
        return rear == null;
    }

    int queuesize() {
        return size;
    }

    void print() {
        if (front == null) {
            System.out.print("Queue is empty");
            return;
        }
        node temp = front;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
}
public class _06_LLQueue {
    public static void main(String[] args) {
        queue q = new queue();

        q.push(10);
        q.push(20);
        q.push(30);
        System.out.println(q.queuesize());
        q.print();
        System.out.println(q.pop());
        System.out.println(q.peek());
        System.out.println(q.queueEmpty());

        q.print();
    }
}
