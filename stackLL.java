package assignment;

public class StackLL {

    class Node {
        int data;
        Node next;

        Node(int d) {
            data = d;
            next = null;
        }
    }

    Node top = null;

    void push(int d) {
        Node n = new Node(d);
        n.next = top;
        top = n;
        System.out.println(d + " pushed");
    }

    void pop() {
        if (top == null) {
            System.out.println("Stack Underflow");
        } else {
            System.out.println("Popped: " + top.data);
            top = top.next;
        }
    }

    void peek() {
        if (top == null)
            System.out.println("Stack is Empty");
        else
            System.out.println("Top element: " + top.data);
    }

    void display() {
        Node t = top;

        if (top == null) {
            System.out.println("Stack is Empty");
        } else {
            while (t != null) {
                System.out.println(t.data);
                t = t.next;
            }
        }
    }

    public static void main(String[] args) {
        StackLL s = new StackLL();

        s.push(10);
        s.push(20);
        s.push(30);

        s.display();
        s.peek();
        s.pop();
        s.display();
    }
}
