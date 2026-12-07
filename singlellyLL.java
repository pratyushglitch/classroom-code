package exp1;
public class node {

    int data;
    node next;
    node head = null;

    node() {
        this.head = null;
    }

    node(int data) {
        this.data = data;
        this.next = null;
    }

    public void insertAtBegning(int data) {

        node newNode = new node(data);

        newNode.next = head;
        head = newNode;
    }

    public void insertAtAnyPosition(int data, int pos) {

        node newNode = new node(data);

        if(pos < 1) {
            System.out.println("Invalid Position");
            return;
        }

        if(pos == 1) {
            newNode.next = head;
            head = newNode;
            return;
        }

        node temp = head;

        for(int i = 1; i < pos - 1 && temp != null; i++) {
            temp = temp.next;
        }

        if(temp == null) {
            System.out.println("Invalid Position");
            return;
        }

        newNode.next = temp.next;
        temp.next = newNode;
    }

    public void DeleteAtBeginning() {

        if(head == null) {
            System.out.println("List is Empty");
            return;
        }

        head = head.next;
    }

    public void deleteAtAnyPosition(int pos) {

        if(head == null || pos < 1) {
            System.out.println("Invalid Position");
            return;
        }

        if(pos == 1) {
            head = head.next;
            return;
        }

        node temp = head;

        for(int i = 1; i < pos - 1 && temp != null; i++) {
            temp = temp.next;
        }

        if(temp == null || temp.next == null) {
            System.out.println("Invalid Position");
            return;
        }

        temp.next = temp.next.next;
    }

    public void traversal() {

        node temp = head;

        if(temp == null) {
            System.out.println("List is Empty!");
            return;
        }

        System.out.print("HEAD");

        while(temp != null) {
            System.out.print(" -> [" + temp.data + "]");
            temp = temp.next;
        }

        System.out.println(" -> NULL");
    }

    public void Searching(int key) {

        node temp = head;
        int pos = 1;

        while(temp != null) {

            if(temp.data == key) {
                System.out.println("Found at Position: " + pos);
                return;
            }

            temp = temp.next;
            pos++;
        }

        System.out.println("Element Not Found");
    }

    public void reverseIterative() {

        node prev = null;
        node curr = head;
        node next = null;

        while(curr != null) {

            next = curr.next;
            curr.next = prev;

            prev = curr;
            curr = next;
        }

        head = prev;
    }

    public static void main(String[] args) {

        node list = new node();
        list.insertAtBegning(30);
        list.insertAtBegning(20);
        list.insertAtAnyPosition(40, 3);
        System.out.println("Original List:");
        list.traversal();
        list.Searching(20);
        list.insertAtAnyPosition(30, 3);
        System.out.println("After Insertion:");
        list.traversal();
        list.deleteAtAnyPosition(2);
        System.out.println("After Deletion:");
        list.traversal();
        list.reverseIterative();
        System.out.println("After Iterative Reversal:");
        list.traversal();
    }
}
