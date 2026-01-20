class Node {
    int data;
    Node left, right;

    Node(int value) {
        data = value;
        left = right = null;
    }
}
class nodeInsertion {
    public Node insert(Node root, int value) {
            if (root == null) {
                return new Node(value);
            }
            if (value < root.data)
                root.left = insert(root.left, value);
            else
                root.right = insert(root.right, value);
            return root;
        }
        void postorder(Node root) {
        if(root==null){
            return;
        }
    }

    
}
