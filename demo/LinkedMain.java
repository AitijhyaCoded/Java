package demo;
class Node{
    int data;
    Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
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

    void delete(int val){
        if (head == null) return;
        if (head.data == val) {
            head = head.next;
            return;
        }

        Node ptr = head;
        while (ptr.next != null && ptr.next.data != val){
            ptr = ptr.next;
        }

        if (ptr.next != null) { 
            ptr.next = ptr.next.next;
        } else {
            System.out.println("Node " + val + " not found");
        }
    }

    void printList(){
        Node ptr = head;
        System.out.print("LinkedList: ");
        while (ptr != null){
            System.out.print(ptr.data + " ");
            ptr = ptr.next;
        }
        System.out.println();
    }

    void mergeList(LinkedList list){
        Node ptr = this.head;
        while (ptr.next != null){
            ptr = ptr.next;
        }
        ptr.next = list.head;
    }
}

public class LinkedMain {
    public static void main(String[] args){
        LinkedList list = new LinkedList();
        list.insert(10);
        list.insert(20);
        list.insert(30);
        list.printList(); 
        list.delete(20);
        list.printList(); 
        list.delete(40); 

        LinkedList list2 = new LinkedList();
        list2.insert(5);
        list2.insert(15);
        list2.insert(45);
        list2.printList(); 
        list.mergeList(list2);
        list.printList();
    }
}
