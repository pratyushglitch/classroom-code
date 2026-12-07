public class CircularLL {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    Node head = null;

    public void insertAtBeginning(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            newNode.next = head;
            return;
        }

        Node temp = head;

        while (temp.next != head) {
            temp = temp.next;
        }

        newNode.next = head;
        temp.next = newNode;
        head = newNode;
    }
    public void insertAtAnyPosition(int data, int pos) {

        if (pos < 1) {
            System.out.println("Invalid Position");
            return;
        }

        Node newNode = new Node(data);

        if (pos == 1) {
            insertAtBeginning(data);
            return;
        }

        if (head == null) {
            System.out.println("Invalid Position");
            return;
        }

        Node temp = head;

        for (int i = 1; i < pos - 1 && temp.next != head; i++) {
            temp = temp.next;
        }

        if (temp.next == head && pos > 1) {
            if (pos != getLength() + 1) {
                System.out.println("Invalid Position");
                return;
            }
        }

        newNode.next = temp.next;
        temp.next = newNode;
    }
    public int getLength() {
        if (head == null) {
            return 0;
        }

        int count = 0;
        Node temp = head;

        do {
            count++;
            temp = temp.next;
        } while (temp != head);

        return count;
    }

    public void deleteAtBeginning() {

        if (head == null) {
            System.out.println("List is Empty");
            return;
        }

        if (head.next == head) {
            head = null;
            return;
        }

        Node temp = head;

        while (temp.next != head) {
            temp = temp.next;
        }

        head = head.next;
        temp.next = head;
    }

    public void deleteAtAnyPosition(int pos) {

        if (head == null || pos < 1 || pos > getLength()) {
            System.out.println("Invalid Position");
            return;
        }

        if (pos == 1) {
            deleteAtBeginning();
            return;
        }

        Node temp = head;

        for (int i = 1; i < pos - 1; i++) {
            temp = temp.next;
        }

        temp.next = temp.next.next;
    }
    public void traversal() {

        if (head == null) {
            System.out.println("List is Empty");
            return;
        }

        Node temp = head;

        System.out.print("HEAD -> ");

        do {
            System.out.print("[" + temp.data + "] -> ");
            temp = temp.next;
        } while (temp != head);

        System.out.println("(BACK TO HEAD)");
    }
    public void Searching(int key) {

        if (head == null) {
            System.out.println("List is Empty");
            return;
        }

        Node temp = head;
        int pos = 1;

        do {
            if (temp.data == key) {
                System.out.println("Found at Position: " + pos);
                return;
            }

            temp = temp.next;
            pos++;

        } while (temp != head);

        System.out.println("Element Not Found");
    }

    public void reverseIterative() {

        if (head == null || head.next == head) {
            return;
        }

        Node tail = head;

        while (tail.next != head) {
            tail = tail.next;
        }

        Node prev = tail;
        Node curr = head;
        Node next;

        do {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;

        } while (curr != head);

        head = prev;
    }
    public static void main(String[] args) {

        CircularLL list = new CircularLL();
        list.insertAtBeginning(30);
        list.insertAtBeginning(20);
        list.insertAtAnyPosition(40, 3);
        System.out.println("Original List:");
        list.traversal();
        list.Searching(20);
        list.insertAtAnyPosition(30, 3);
        System.out.println("After Insertion:");
        list.traversal();
        list.deleteAtBeginning();
        System.out.println("After Deletion At Beginning:");
        list.traversal();
        list.deleteAtAnyPosition(2);
        System.out.println("After Deletion At Position:");
        list.traversal();
        list.reverseIterative();
        System.out.println("After Iterative Reversal:");
        list.traversal();
    }
}
