
public class DoublyLL {

    static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    Node head = null;

    public void insertAtBeginning(int data) {

        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }

    public void insertAtAnyPosition(int data, int pos) {

        if (pos < 1) {
            System.out.println("Invalid Position");
            return;
        }

        if (pos == 1) {
            insertAtBeginning(data);
            return;
        }

        Node temp = head;

        for (int i = 1; i < pos - 1 && temp != null; i++) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Invalid Position");
            return;
        }

        Node newNode = new Node(data);

        newNode.next = temp.next;
        newNode.prev = temp;

        if (temp.next != null) {
            temp.next.prev = newNode;
        }

        temp.next = newNode;
    }
    public void deleteAtBeginning() {

        if (head == null) {
            System.out.println("List is Empty");
            return;
        }

        head = head.next;

        if (head != null) {
            head.prev = null;
        }
    }
    public void deleteAtAnyPosition(int pos) {

        if (head == null || pos < 1) {
            System.out.println("Invalid Position");
            return;
        }

        if (pos == 1) {
            deleteAtBeginning();
            return;
        }

        Node temp = head;

        for (int i = 1; i < pos && temp != null; i++) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Invalid Position");
            return;
        }

        if (temp.prev != null) {
            temp.prev.next = temp.next;
        }

        if (temp.next != null) {
            temp.next.prev = temp.prev;
        }
    }
    public void traversal() {

        if (head == null) {
            System.out.println("List is Empty");
            return;
        }

        Node temp = head;

        System.out.print("NULL <- ");

        while (temp != null) {
            System.out.print("[" + temp.data + "]");

            if (temp.next != null) {
                System.out.print(" <-> ");
            }

            temp = temp.next;
        }

        System.out.println(" -> NULL");
    }
    public void Searching(int key) {

        Node temp = head;
        int pos = 1;

        while (temp != null) {

            if (temp.data == key) {
                System.out.println("Found at Position: " + pos);
                return;
            }

            temp = temp.next;
            pos++;
        }

        System.out.println("Element Not Found");
    }
    public void reverseIterative() {

        Node curr = head;
        Node temp = null;

        while (curr != null) {

            temp = curr.prev;
            curr.prev = curr.next;
            curr.next = temp;

            curr = curr.prev;
        }

        if (temp != null) {
            head = temp.prev;
        }
    }

    public static void main(String[] args) {
        DoublyLL list = new DoublyLL();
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
