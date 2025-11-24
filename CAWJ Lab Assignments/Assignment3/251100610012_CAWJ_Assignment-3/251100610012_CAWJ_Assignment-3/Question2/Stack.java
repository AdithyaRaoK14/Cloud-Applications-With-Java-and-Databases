package Question2;

public class Stack {
    private int maxSize;
    private int[] stackArray;
    private int top;

    public void createNew(int size) {
        maxSize = size;
        stackArray = new int[maxSize];
        top = -1;
    }

    public void push(int value) {
        if (top == maxSize - 1) {
            System.out.println("Stack Overflow! Cannot push " + value);
            return;
        }
        stackArray[++top] = value;
        System.out.println(value + " pushed onto stack.");
    }

    public int pop() {
        if (empty()) {
            System.out.println("Stack Underflow! Cannot pop.");
            return -1;
        }
        int poppedValue = stackArray[top--];
        System.out.println(poppedValue + " popped from stack.");
        return poppedValue;
    }

    public void display() {
        if (empty()) {
            System.out.println("Stack is empty.");
            return;
        }
        System.out.print("Stack contents (top to bottom): ");
        for (int i = top; i >= 0; i--) {
            System.out.print(stackArray[i] + " ");
        }
        System.out.println();
    }

    public boolean empty() {
        return top == -1;
    }
}
