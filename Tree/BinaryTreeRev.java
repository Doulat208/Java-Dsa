import java.util.*;

public class BinaryTreeRev {
    
    private static class Node{
        int value;
        Node left;
        Node right;

        public Node(int value){
            this.value = value;
        }
    }

    private Node root;

    public void add(Scanner sc){
        System.out.println("Enter the value of root node");
        int temp = sc.nextInt();
        root = new Node(temp);
        add(sc, root);
    }

    public void add(Scanner sc, Node root){
        System.out.println("If you want to add left value of " + root.value + " enter 1-yes / 0-no: ");
        int option = sc.nextInt();
        if(option == 1){
            System.out.println("Enter your Left value: ");
            int value = sc.nextInt();
            root.left = new Node(value);
            add(sc, root.left);
        }
        
        System.out.println("If you want to add right value of " + root.value + " enter 1-yes / 0-no: ");
        option = sc.nextInt();
        if(option == 1){
            System.out.println("Enter your Right value: ");
            int value = sc.nextInt();
            root.right = new Node(value);
            add(sc, root.right);
        }
        
    }


    public void display(Node root){
        if(root == null) return;
        System.out.print(root.value + " ");
        display(root.left);
        display(root.right);
    }

    public void display(){
        display(root);
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BinaryTreeRev root = new BinaryTreeRev();
        root.add(sc);
        root.display();
    }
}
