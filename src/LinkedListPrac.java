//Creating linked list
/*
class Node{
    int data;
    Node next;

    Node(int data){
        this.data = data;
        this.next = null;
    }
}
public class LinkedListPrac {
    public static void main(String[] args){
        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);

        while (head != null){
            System.out.print(head.data + " ");
            head = head.next;
        }
    }
}
*/

// traversing LL using iterative approach
/*
class Node{
    int data;
    Node next;

    Node(int data){
        this.data = data;
        this.next = null;
    }
}
public class LinkedListPrac {
    public void traverse(Node head){
        while (head != null){
            System.out.print(head.data);
            if (head.next != null){
                System.out.print("->");
            }
            head = head.next;
        }
    }
    public static void main(String[] args){
        Node head = new Node(100);
        head.next = new Node(200);
        head.next.next = new Node(300);

        LinkedListPrac obj = new LinkedListPrac();
        obj.traverse(head);
    }
}

 */
//RECURSIVE APPROACH
