class Stack {
    int[] s;
    int top = -1;
    int N;

    // Constructor to set size
    Stack(int size) {
        N = size;
        s = new int[N];
    }

    void push(int x) {
        if (top == N - 1)
            System.out.println("Stack OverFlow\n");
        else {
            top = top + 1;
            s[top] = x;
        }
    }

    void pop() {
        if (top == -1)
            System.out.println("Stack Underflow\n");
        else
            top = top - 1;
    }

    void peek() {
        if (top == -1)
            System.out.println("Stack is EMPTY\n");
        else
            System.out.println("Top element : " + s[top]);
    }

    int isFull() {
        return (top == N - 1) ? 1 : 0;
    }

    int isEmpty() {
        return (top == -1) ? 1 : 0;
    }

    void stackSize() {
        System.out.println("Count : " + (top + 1));
    }

    void display() {
        for (int i = top; i >= 0; i--)
            System.out.print(s[i] + " ");
        System.out.println();
    }
}


public class _02_ArrayStack {
	public static void main(String[] args) {

		Stack s1 = new Stack(5);

		s1.push(10);
		s1.push(20);
		s1.push(30);
		s1.push(40);
		s1.push(50);
		s1.display();

		s1.push(70); // Overflow

		s1.pop();
		s1.pop();
		s1.pop();
		s1.display();

		s1.push(60);
		s1.display();

		s1.peek();
		s1.stackSize();

		s1.pop();
		s1.pop();
		s1.pop();
		s1.pop();

		s1.push(10);
		s1.push(20);
		s1.push(30);
		s1.push(40);
		s1.push(50);

		if (s1.isFull() == 1)
			System.out.println("Stack is FULL\n");
		else
			System.out.println("Stack is Not FULL");

		s1.pop();
		s1.pop();
		s1.pop();
		s1.pop();
		s1.pop();

		if (s1.isEmpty() == 1)
			System.out.println("Stack is EMPTY\n");
		else
			System.out.println("Stack is Not EMPTY");
	}
}

