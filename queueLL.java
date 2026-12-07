package assignment;

public class QueueLL {

    class Node {
        int data;
        Node next;

        Node(int d) {
            data = d;
            next = null;
        }
    }

    Node front = null, rear = null;

    void enqueue(int d) {
        Node n = new Node(d);

        if (rear == null) {
            front = rear = n;
        } else {
            rear.next = n;
            rear = n;
        }

        System.out.println(d + " inserted");
    }

    void dequeue() {
        if (front == null) {
            System.out.println("Queue Underflow");
        } else {
            System.out.println("Deleted: " + front.data);
            front = front.next;

            if (front == null) {
                rear = null;
            }
        }
    }

    void peek() {
        if (front == null) {
            System.out.println("Queue is Empty");
        } else {
            System.out.println("Front element: " + front.data);
        }
    }

    void display() {
        if (front == null) {
            System.out.println("Queue is Empty");
        } else {
            Node t = front;

            System.out.println("Queue elements:");
            while (t != null) {
                System.out.println(t.data);
                t = t.next;
            }
        }
    }

    public static void main(String[] args) {
        QueueLL q = new QueueLL();

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        q.display();
        q.peek();
        q.dequeue();
        q.display();
    }
}
