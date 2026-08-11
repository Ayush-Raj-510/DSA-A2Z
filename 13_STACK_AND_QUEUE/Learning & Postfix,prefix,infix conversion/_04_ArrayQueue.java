class Queue {
    int arr[];
    int front, rear, size;

    Queue(int size) {
        this.size = size;
        arr = new int[size];
        front = 0;
        rear = -1;
    }

    void enqueue(int x) {
        if (rear == size - 1) {
            System.out.println("Queue Overflow");
            return;
        }
        else {
            rear = rear + 1;
            arr[rear] = x;
        }
    }

    int dequeue() {
        if (front > rear) {
            System.out.println("Queue Underflow");
            return -1;
        }
        int value = arr[front];
        front = front + 1;
        return value;
    }


    int peek() {
        if (front > rear) {
            System.out.println("Queue is Empty");
            return -1;
        }
        return arr[front];
    }

    boolean isEmpty() {
        return front > rear;
    }

    int queueSize() {
        if (front > rear)
            return 0;
        return rear - front + 1;
    }

    void display() {
        if (front > rear) {
            System.out.println("Queue is Empty");
            return;
        }
        for (int i = front; i <= rear; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}

class _04_ArrayQueue {
    public static void main(String[] args) {
        Queue q = new Queue(5);

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        q.display();
        System.out.println(q.queueSize());

        System.out.println(q.dequeue());
        System.out.println(q.peek());
        System.out.println(q.isEmpty());
        System.out.println(q.queueSize());

        q.display();
    }
}
