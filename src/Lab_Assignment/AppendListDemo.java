package Lab_Assignment;

class IntLinkedList {

    private Node head;

    private static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public void add(int data) {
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
    }

    public void appendList(IntLinkedList list2) {

        if (head == null) {
            head = list2.head;
            list2.head = null;
            return;
        }

        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }

        while (list2.head != null) {
            Node movingNode = list2.head;
            list2.head = list2.head.next;

            movingNode.next = null;
            temp.next = movingNode;
            temp = movingNode;
        }
    }

    public void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
}

public class AppendListDemo {

    public static void main(String[] args) {

        IntLinkedList list1 = new IntLinkedList();
        list1.add(22);
        list1.add(33);
        list1.add(44);
        list1.add(55);

        IntLinkedList list2 = new IntLinkedList();
        list2.add(66);
        list2.add(77);
        list2.add(88);
        list2.add(99);

        list1.appendList(list2);

        System.out.print("List after appending: ");
        list1.display();
    }
}

