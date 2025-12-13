import java.util.Scanner;

public class AVLTree {
    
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
        root = populate(sc, root);
    }

    public Tree populate(Scanner sc, Tree root){
        System.out.println("Enter a value or -1 : ");
        int n = sc.nextInt();
        while(n != -1){
            root = addNode(root, n);
            System.out.println("Enter a value or -1 : ");
            n = sc.nextInt();
        }
        return root;

    }

    public Tree addNode(Tree root, int n){

        // if(n <= root.value){
        //     if(root.left != null) root.left = addNode(root.left, n);
        //     else root.left = new Tree(n);
        //     // Here in  every iteration back afer adding it check the roation and do it if needed
        //     return rotate(root);
        // }else{
        //     if(root.right != null) root.right = addNode(root.right, n);
        //     else root.right = new Tree(n);
        //     // Here in  every iteration back afer adding it check the roation and do it if needed
        //     return rotate(root);
        // }

        if(root == null) return new Tree(n);

        if(n <= root.value) root.left = addNode(root.left, n);
        else root.right = addNode(root.right, n);

        return rotate(root);
    }

    public int height(Tree root){
        if(root == null) return -1;
        int left = 1 + height(root.left);
        int right = 1 + height(root.right);
        return Math.max(left, right);
    }

    public Tree rotate(Tree root){
        // Left Heavy
        if(height(root.left) - height(root.right) > 1){
            // Left Left Case
            if(height(root.left.left) - height(root.left.right) > 0){
                return rightRotate(root);
            }
            // Left Right Case
            if(height(root.left.left) - height(root.left.right) < 0){
                root.left = leftRotate(root.left);
                return rightRotate(root);
            }
        }

        // Right Heavy
        if(height(root.left) - height(root.right) < -1){
            // Right Right Case
            if(height(root.right.left) - height(root.right.right) < 0){
                return leftRotate(root);
            }
            // Right Left Case
            if(height(root.right.left) - height(root.right.right) > 0){
                root.right = rightRotate(root.right);
                return leftRotate(root);
            }
        }

        return root;
    }

    private Tree rightRotate(Tree root){
        Tree temp = root.left;         // 'temp' becomes the new parent (the pivot node 'x')
        Tree temp2 = root.left.right;  // 'temp2' is the inner subtree (T2) that needs reassigning
        
        temp.right = root;             // The original 'root' becomes the right child of 'temp'
        root.left = temp2;             // The inner subtree (T2) becomes the left child of the old 'root'
        
        return temp;                   // Returns 'temp' as the new root of the rotated subtree
    }

    private Tree leftRotate(Tree root){
        Tree temp = root.right;         // 'temp' becomes the new parent (the pivot node 'y')
        Tree temp2 = root.right.left;   // 'temp2' is the inner subtree (T2) that needs reassigning

        temp.left = root;               // The original 'root' becomes the left child of 'temp'
        root.right = temp2;             // The inner subtree (T2) becomes the right child of the old 'root'

        return temp;                    // Returns 'temp' as the new root of the rotated subtree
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
        displayInOrder(root.left);
        System.out.print(root.value + " ");
        displayInOrder(root.right);
    }

    public void displayPostOrder(Tree root){
        if(root == null) return;
        displayPreOrder(root.left);
        displayPreOrder(root.right);
        System.out.print(root.value + " ");
    }

    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        AVLTree avl = new AVLTree();
        avl.populate(sc);
        avl.display();
    }

}
