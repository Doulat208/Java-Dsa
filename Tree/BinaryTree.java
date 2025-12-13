import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Queue;
import java.util.Scanner;

import javax.management.Query;

public class BinaryTree {

    // public BinaryTree{

    // }

    private static class Node {
        int value;
        Node left;
        Node right;

        public Node(int value) {
            this.value = value;
        }
    }

    private Node root;

    public void populate(Scanner scanner) {
        System.out.println("Enter the root Node: ");
        int value = scanner.nextInt();
        root = new Node(value);
        populate(scanner, root);
    }

    public void populate(Scanner scanner, Node node) {
        System.out.println("Do you want to enter left of " + node.value + " (0 / 1): ");
        int left = scanner.nextInt();
        if (left == 1) {
            System.out.println("Enter the value of for thr left of " + node.value);
            int value = scanner.nextInt();
            node.left = new Node(value);
            populate(scanner, node.left);
        }

        System.out.println("Do you want to enter right of " + node.value + " (0/ 1): ");
        int right = scanner.nextInt();
        if (right == 1) {
            System.out.println("Enter the value of for thr left of " + node.value);
            int value = scanner.nextInt();
            node.right = new Node(value);
            populate(scanner, node.right);
        }
    }

    public void display() {
        display(root);
    }

    public void display(Node root) {
        if (root == null)
            return;
        System.out.println(root.value);
        display(root.left);
        display(root.right);
    }

    public void BFS() {
        Queue<Node> qnode = new LinkedList<>();
        qnode.add(this.root);
        BFS(qnode);
    }

    public void BFS(Queue<Node> queue) {
        if (queue.isEmpty())
            return;

        System.out.print(queue.peek().value + " -> ");

        if (queue.peek().left != null)
            queue.add(queue.peek().left);

        if (queue.peek().right != null)
            queue.add(queue.peek().right);

        queue.remove();
        BFS(queue);
    }

    // Code for Level Oreder traversal 
    public List<List<Integer>> levelOrder() {
        return levelOrder(this.root);
    }

    public List<List<Integer>> levelOrder(Node node) {
        List<List<Integer>> result = new ArrayList<>();

        Queue<Node> queue = new LinkedList<>();
        queue.offer(node);

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            List<Integer> res = new ArrayList<>();
            for (int i = 0; i < levelSize; i++) {

                res.add(queue.peek().value);

                if (queue.peek().left != null)
                    queue.add(queue.peek().left);

                if (queue.peek().right != null)
                    queue.add(queue.peek().right);

                queue.remove();
            }
            result.add(res);
        }
        return result;
    }

    // Code for level Order Successor
    public int levelOrderSuccessor(int target) {
        return levelOrderSuccessor(this.root, target);
    }

    public int levelOrderSuccessor(Node node, int target) {
        Queue<Node> queue = new LinkedList<>();
        queue.offer(node);

        while (!queue.isEmpty()) {
            Node curr = queue.poll();

            if (curr.left != null)
                queue.add(curr.left);

            if (curr.right != null)
                queue.add(curr.right);

            if (curr.value == target) {
                if (!queue.isEmpty()) {
                    return queue.peek().value;
                }
            }

        }
        return -1;
    }


    public int countPath(Node node, int sum){
        List<Integer> path = new LinkedList<>();
        return helperCountPath(node, sum, path);
    }

    public int helperCountPath(Node node, int sum, List<Integer> path){
        if(node == null) return 0;

        path.add((node.value));

        int count = 0;
        int s = 0;

        // How many path i can make;
        ListIterator<Integer> itr = path.listIterator(path.size());
        while (itr.hasPrevious()) {
            
            s += itr.previous();

            if(s == sum) {
                count++;
            }
        }

        count += helperCountPath(node.left, sum, path);
        count += helperCountPath(node.right, sum, path);

        // Backtrack before going back
        path.remove(path.size()-1);

        return count;
    }

    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        BinaryTree root = new BinaryTree();
        root.populate(scanner);
        // root.display();
        // root.BFS();
        // System.out.println(root.levelOrder());
        System.out.println(root.levelOrderSuccessor(30));
    }
}
