package LinkedList;

// import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {
        // By colletion class
        // LinkedList<Integer> l = new LinkedList<Integer>();
        
        // By our own custom LL class

        LL list = new LL();

        // // Insert it in first
        list.insertFirst(3);
        list.insertFirst(2);
        list.insertFirst(8);
        list.insertFirst(17);
        
        // Insert it in last
        list.insertLast(99);

        list.insert(4, 5);

        list.display();

        list.insertRecursion(3, 30);
        list.display();

        // // System.out.println(list.deleteFirst());
        // // list.display();
        // System.out.println(list.deleteLast());
        // list.display();
        // System.out.println(list.delete(2));
        // list.display();

        // Doubly Linked List
        // DLL list = new DLL();

        // // Insert it in first
        // list.insertFirst(3);
        // list.insertFirst(2);
        // list.insertFirst(8);
        // list.insertFirst(17);

        // list.display();
        
        // list.insertLast(99);
        // list.insertLast(45);
        
        // list.display();
        
        // list.insertAfter(8,60);
        // list.display();

        // Circular LL
        //  // Insert it in first
        //  CLL list = new CLL();
        //  list.insert(3);
        //  list.insert(2);
        //  list.insert(8);
        //  list.insert(17);
 
        //  list.display();

        //  list.delete(2);
        //  list.display();

    }
}
