class node {
    node next;
    int data;

    node(int data) {
        this.data = data;
        this.next = null;
    }
}

class stack {
    node top;
    int size;

    stack() {
        top = null;
        size = 0;
    }

    void push(int x) {
        node newnode = new node(x);
        newnode.next = top;
        top = newnode;
        size = size + 1;
    }

    int pop() {
        if (top == null) {
            System.out.print("Stack is Empty");
            return -1;
        }
        size = size - 1;
        int value = top.data;
        top = top.next;
        return value;
    }

    int peek() {
        if (top == null) {
            System.out.print("Stack is Empty");
            return -1;
        }
        return top.data;
    }

    boolean stackEmpty() {
        return top == null;
    }

    int stacksize() {
        return size;
    }

    void print() {
        if (top == null) {
            System.out.print("Stack is Empty");
            return;
        }
        node temp = top;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
    
}

public class _05_LLStack {
    public static void main(String[] args) {
        stack s = new stack();
        s.push(55);
        s.push(10);
        s.push(20);
        s.push(30);

        s.print();
        System.out.println("Size: " + s.stacksize());
        System.out.println(s.stackEmpty());
        System.out.println(s.pop());
        System.out.println("Top: " + s.peek());
        System.out.println("Size: " + s.stacksize());
    }
}
