package demo;
class Node{
    int data;
    Node next;
    Node down;

    public Node(int data) {
        this.data = data;
        this.next = null;
        this.down = null;
    }
}

class LinkedList{
    Node head;

    public LinkedList() {
        this.head = null;
    }
    
    void insert(int val){
        Node newNode = new Node(val);
        if (head == null) head = newNode;
        else{
            Node ptr = head;
            while (ptr.next != null) {
                ptr = ptr.next;
            }
            ptr.next = newNode;
        }
    }

    void mergeDown(LinkedList list){
        Node ptr = this.head;
        Node ptr2 = list.head;
        while (ptr != null) {
            ptr.down = ptr2;
            ptr = ptr.next;
            ptr2 = ptr2.next;
        }
        
    }

    void printList(){
        Node ptr = head;
        System.out.println("LinkedList: ");
        while (ptr != null){
            System.out.print(ptr.data + " -> ");
            ptr = ptr.next;
        }
        System.out.print("null");
        System.out.println();
        ptr = head;
        while (ptr != null){
            System.out.print(" |   ");
            ptr = ptr.next;
        }
        System.out.println();
        ptr = head;
        while (ptr != null){
            System.out.print(" v   ");
            ptr = ptr.next;
        }
        System.out.println();
        ptr = head;
        while (ptr != null){
            System.out.print(ptr.down.data + " -> ");
            ptr = ptr.next;
        }
        System.out.print("null");
        System.out.println();
    }
}

public class LinkedDown {
    public static void main(String[] args){
        LinkedList list = new LinkedList();
        list.insert(10);
        list.insert(20);
        list.insert(30);
        
        LinkedList list2 = new LinkedList();
        list2.insert(15);
        list2.insert(35);
        list2.insert(65);

        list.mergeDown(list2);
        list.printList(); 

    }
}
