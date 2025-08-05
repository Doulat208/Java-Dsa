package LinkedList;

public class LL {

    private Node head;
    private Node tail;
    private int size;

    public LL(){
        this.size = 0;
    }

    public void insertFirst(int val){
        Node node = new Node(val);
        node.next = head;
        head = node;

        if(tail == null){
            tail = head;
        }
        size += 1;
    }

    public void insertLast(int val){
        Node node = new Node(val);
        if(tail == null){
            node.next = head;
            head = node;
            tail = head;
            return;
        }
        tail.next = node;
        tail = node;
        size += 1;
    }

    public void insert(int val, int index){
        if(index == 0){
            insertFirst(val);
            return;
        }
        if(index == size){
            insertLast(val);
            return;
        }
        Node temp= head;
        for(int i =1; i<index; i++){
            temp = temp.next;
        }
        Node node = new Node(val, temp.next);
        temp.next = node;
        size+=1;

    }


    // Insert using recursion
    public void insertRecursion(int index, int value){
        head = insertRec(value, index, head);
    }

    private Node insertRec(int val, int index, Node node){
        if(index == 0){     // when the index is 0 we create a new node
            Node temp = new Node(val, node);        // it point to  the node from which it called, Whichis the next node
            size++;
            return temp;    // return the new node
        }
        node.next = insertRec(val, index-1, node.next); // call the next node with index-1
        return node;
    }

    public int deleteFirst(){
        int val = head.value;
        head = head.next;
        if(head == null){
            tail = null;
        }
        return val;
    }

    public int deleteLast(){
        if(size <= 1){
            return deleteFirst();
        }
        Node secondLast = get(size - 2);
        int val = tail.value;
        tail = secondLast;
        tail.next = null;

        return val;
    }

    public int delete(int index){
        if(index == 0) deleteFirst();
        if(index == size - 1) deleteLast();

        Node prev = get( index -1);
        int val = prev.next.value; // Return the vaklue
        prev.next = prev.next.next; // Pointing to the next node

        return val;
    }

    public Node get(int index){
        Node node = head;
        for(int i = 0;i < index;i++){
            node = node.next;
        }
        return node;
    }

    public Node findvalue(int v){ 
        Node node = head;
        while(node != null){
            if(node.value == v){
                return node;
            }
            node = node.next;
        }
        return node;
    }

    public void display(){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.value + " --> ");
            temp = temp.next;
        }
        System.out.println("End");

    }



    // the Node class
    private class Node{
        private int value;
        private Node next;

        public Node(int value){
            this.value = value;
        }

        public Node(int value, Node next){
            this.value = value;
            this.next = next;
        }

    }
}
