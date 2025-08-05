import java.util.Scanner;

public class BinaryTree {

    // public BinaryTree{

    // }

    private static class Node{
        int value;
        Node left;
        Node right;

        public Node(int value){
            this.value = value;
        }
    } 

    private Node root;

    public void populate (Scanner scanner){
        System.out.println("Enter the root Node: ");
        int value = scanner.nextInt();
        root = new Node(value);
        populate(scanner, root);
    }

    public void populate(Scanner scanner, Node node){
        System.out.println("Do you want to enter left of " + node.value + " (0 / 1): ");
        int left = scanner.nextInt();
        if(left == 1){
            System.out.println("Enter the value of for thr left of " + node.value);
            int value = scanner.nextInt();
            node.left = new Node(value);
            populate(scanner, node.left);
        }

        System.out.println("Do you want to enter right of " + node.value + " (0/ 1): ");
        int right = scanner.nextInt();
        if(right == 1){
            System.out.println("Enter the value of for thr left of " + node.value);
            int value = scanner.nextInt();
            node.right = new Node(value);
            populate(scanner, node.right);
        }
    }

    public void display(){
        display(root);
    }

    public void display(Node root){
        if(root == null) return;
        System.out.println(root.value);
        display(root.left);
        display(root.right);
    }


    public static void main(String args[]){
        Scanner scanner = new Scanner(System.in);
        BinaryTree root = new BinaryTree();
        root.populate(scanner);
        root.display();
    }
}
