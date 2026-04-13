public class doublystructure {
    
//class DoublyLL {
    class Node {
        int data;
        Node prev, next;

        Node(int data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }
    private Node head = null;
    // Insert at the beginning
    public void insertAtBeginning(int data) {
        Node newNode = new Node(data);
        if (head != null) {
            head.prev = newNode;
            newNode.next = head;
        }
        head = newNode;
    }
    // Insert at the end
    public void insertAtEnd(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
        newNode.prev = temp;
    }
    // Insert at a specific position (1-based index)
    public void insertAtPosition(int data, int position) {
        if (position <= 0) {
            System.out.println("Invalid position.");
            return;
        }
        if (position == 1) {
            insertAtBeginning(data);
            return;
        }
        Node newNode = new Node(data);
        Node temp = head;
        int count = 1;
        while (temp != null && count < position - 1) {
            temp = temp.next;
            count++;
        }
        if (temp == null) {
            System.out.println("Position out of bounds.");
            return;
        }
        newNode.next = temp.next;
        newNode.prev = temp;
        if (temp.next != null) {
            temp.next.prev = newNode;
        }
        temp.next = newNode;
    }
    // Delete from the beginning
    public void deleteFromBeginning() {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }
        head = head.next;
        if (head != null) {
            head.prev = null;
        }
    }
    // Delete from the end
    public void deleteFromEnd() {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }
        if (head.next == null) {
            head = null;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.prev.next = null;
    }
    // Delete from a specific position (1-based index)
    public void deleteFromPosition(int position) {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }
        if (position <= 0) {
            System.out.println("Invalid position.");
            return;
        }
        if (position == 1) {
            deleteFromBeginning();
            return;
        }
        Node temp = head;
        int count = 1;
        while (temp != null && count < position) {
            temp = temp.next;
            count++;
        }
       if (temp == null) {
            System.out.println("Position out of bounds.");
            return;
        }
        if (temp.next != null) {
            temp.next.prev = temp.prev;
        }
        if (temp.prev != null) {
            temp.prev.next = temp.next;
        }
    }
    // Delete the entire linked list
    public void deleteEntireList() {
        head = null; // Garbage collector will free memory
        System.out.println("Entire list deleted.");
    }
    // Forward traversal
    public void forwardTraversal() {
        Node temp = head;
        if (temp == null) {
            System.out.println("List is empty.");
            return;
        }
        System.out.print("Forward Traversal: ");
        while (temp != null) {
            System.out.print(temp.data + " <-> ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }

    // Backward traversal
    public void backwardTraversal() {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next; // Move to the end of the list
        }
        System.out.print("Backward Traversal: ");
        while (temp != null) {
            System.out.print(temp.data + " <-> ");
            temp = temp.prev;
        }
        System.out.println("NULL");
    }
    public static void main(String[] args) {
        doublystructure list = new doublystructure();
        System.out.println(" Insertion Operations ");
        list.insertAtBeginning(30);
        list.insertAtBeginning(10);
        list.insertAtEnd(50);
        list.insertAtEnd(70);
        list.insertAtPosition(20, 2);
        list.insertAtPosition(60, 5);
        list.forwardTraversal();
        list.backwardTraversal();
        System.out.println("\n Deletion Operations");
        list.deleteFromBeginning();
        list.forwardTraversal();
        list.deleteFromEnd();
        list.forwardTraversal();
        list.deleteFromPosition(3);
        list.forwardTraversal();
        System.out.println("\n Delete Entire List ");
        list.deleteEntireList();
        list.forwardTraversal();
        System.out.println("Name: Ashhar Farooq");
        System.out.println("Seat number: EB25210006018");
    }
}

