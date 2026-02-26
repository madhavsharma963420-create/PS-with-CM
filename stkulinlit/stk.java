package stkulinlit;
class stk {

    // Node class
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    Node top; // top of stack

    // Push operation
    public void push(int value) {
        Node newNode = new Node(value);

        if (top == null) {
            top = newNode;
        } else {
            newNode.next = top;
            top = newNode;
        }

        System.out.println(value + " pushed into stack");
    }

    // Pop operation
    public void pop() {
        if (top == null) {
            System.out.println("Stack Underflow");
            return;
        }

        System.out.println(top.data + " popped from stack");
        top = top.next;
    }

    // Peek operation
    public void peek() {
        if (top == null) {
            System.out.println("Stack is Empty");
        } else {
            System.out.println("Top element is: " + top.data);
        }
    }

    // Check if empty
    public boolean isEmpty() {
        return top == null;
    }

    // Main method
    public static void main(String[] args) {
        stk stack = new stk();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        stack.peek();

        stack.pop();
        stack.peek();
    }
}