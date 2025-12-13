import java.util.Scanner;

public class BinarySearchTree {
    
    class Tree{
        int value;
        Tree left;
        Tree right;

        Tree(int value){
            this.value = value;
        }
    }

    private Tree root;

    public void populate(Scanner sc){
        System.out.println("Enter the root value: ");
        int value = sc.nextInt();
        root = new Tree(value);
        populate(sc, root);
    }

    public void populate(Scanner sc, Tree root){
        System.out.println("Enter a value or -1 : ");
        int n = sc.nextInt();
        while(n != -1){
            addNode(root, n);
            System.out.println("Enter a value or -1 : ");
            n = sc.nextInt();
        }

    }

    public void addNode(Tree root, int n){
        if(n <= root.value){
            if(root.left != null) addNode(root.left, n);
            else root.left = new Tree(n);
            return;
        }else{
            if(root.right != null) addNode(root.right, n);
            else root.right = new Tree(n);
            return;
        }
    }

    public void display(){
        System.out.println("Preorder : ");
        displayPreOrder(root);
        System.out.println();
        System.out.println("Inorder : ");
        displayInOrder(root);
        System.out.println();
        System.out.println("Postoredr : ");
        displayPostOrder(root);
        System.out.println();
    }

    public void displayPreOrder(Tree root){
        if(root == null) return;
        System.out.print(root.value + " ");
        displayPreOrder(root.left);
        displayPreOrder(root.right);
    }

    public void displayInOrder(Tree root){
        if(root == null) return;
        displayPreOrder(root.left);
        System.out.print(root.value + " ");
        displayPreOrder(root.right);
    }

    public void displayPostOrder(Tree root){
        if(root == null) return;
        displayPreOrder(root.right);
        displayPreOrder(root.left);
        System.out.print(root.value + " ");
    }

    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        BinarySearchTree bst = new BinarySearchTree();
        bst.populate(sc);
        bst.display();
    }

}
