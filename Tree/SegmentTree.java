public class SegmentTree {

    public static void main(String[] args) {
        int[] arr = { 3, 5, 1, 5, 8, 6 };

        SegmentTree sg = new SegmentTree(arr);
        sg.display();
        System.out.println(sg.query(2, 4));

        sg.update(2, 4);
        System.out.println(sg.query(2, 4));

    }

    private static class Node {
        int data;
        int startIndex;
        int endIndex;
        Node left;
        Node right;

        public Node(int startIndex, int endIndex) {
            this.startIndex = startIndex;
            this.endIndex = endIndex;
        }

    }

    Node root;

    public SegmentTree(int[] arr) {
        // Create a Tree using array;
        this.root = createTree(arr, 0, arr.length - 1);
    }

    public Node createTree(int[] arr, int start, int end) {
        // Leaft Node;
        if (start == end) {
            Node leaf = new Node(start, end);
            leaf.data = arr[start];
            return leaf;
        }
        // Create a node for current index
        Node node = new Node(start, end);
        int mid = start + (end - start) / 2;

        // We can calculate it here but it will increase the tc so we an do it in
        // recursion also
        // int sum = 0;
        // for(int i = start; i <= end; i++){
        // sum += arr[i];
        // }
        // node.data = sum;

        node.left = createTree(arr, start, mid);
        node.right = createTree(arr, mid + 1, end);

        // Here it calculate the data using its left data + right data using recursion
        node.data = node.left.data + node.right.data;

        return node;
    }

    public void display() {
        display(this.root);
    }

    private void display(Node node) {
        System.out.println("Node start: " + node.startIndex + " End: " + node.endIndex + " Data: " + node.data);
        if (node.left != null)
            display(node.left);
        if (node.right != null)
            display(node.right);
    }

    public int query(int si, int ei) {
        return query(this.root, si, ei);
    }

    private int query(Node node, int si, int ei) {
        if (node == null)
            return 0;
        if (node.startIndex >= si && node.endIndex <= ei) {
            return node.data;
        }

        int mid = (node.startIndex + node.endIndex) / 2;
        int left = 0;
        int right = 0;

        if (si <= mid) {
            left = query(node.left, si, ei);
        }

        if (ei > mid) {
            right = query(node.right, si, ei);
        }

        return left + right;

    }

    public void update(int index, int value) {
        update(this.root, index, value);
    }

    private void update(Node node, int index, int value) {


        if (index == node.startIndex && index == node.endIndex) {
            node.data = value;
            return;
        }

        int mid = (node.startIndex + node.endIndex) / 2;
        
        if (index <= mid)
            update(node.left, index, value);

        if (index > mid)
            update(node.right, index, value);

        node.data = node.left.data + node.right.data;
    }

}
