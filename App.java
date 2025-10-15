

public class App {
    public class Main {
    public static void main(String[] args) {
        DoubleLinkedList doublelist = new DoubleLinkedList();

        doublelist.printForward();
        doublelist.add(1);
        doublelist.add(2);
        doublelist.add(3);
        doublelist.add(4);
        doublelist.add(5);
        doublelist.printForward();
        System.out.println("--------------------------");
        doublelist.printBackward();

    }
}
public class Node {
    int data;
    Node next;
    Node prev;
    public Node(int data) {
        this.data = data;
    }
}
public class DoubleLinkedList {
    Node head;

    public void add (int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;//Guarda el nuevo nodo
        newNode.prev = current;//En e nuevo nodo guarda la referencia del anterior
    }
        public void printForward(){
            if(head == null){
                System.out.println("La lista esta vacia");
                return;
            }
            Node current = head;
            while(current!=null){
                System.out.println(current.data);
                current=current.next;
            }
            System.out.println("Null");
        }

        public void printBackward(){
        if(head == null){
                System.out.println("La lista esta vacia");
                return;
        }
        Node current = head;
        while(current.next!=null){
            current=current.next;
        }
        while(current!=null){
            System.out.println(current.data);
            current=current.prev;
        }
        }
    }
}
