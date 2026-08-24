public class AVLInsertion {
    private static class Node {
        int data;
        int height;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.height = 1;
        }
    }

    private Node root;

    private int height(Node node) {
        return node == null ? 0 : node.height;
    }

    private int balanceFactor(Node node) {
        return node == null ? 0 : height(node.left) - height(node.right);
    }

    private void updateHeight(Node node) {
        node.height = 1 + Math.max(height(node.left), height(node.right));
    }

    private Node rightRotate(Node unbalancedNode) {
        Node newRoot = unbalancedNode.left;
        Node movedSubtree = newRoot.right;

        newRoot.right = unbalancedNode;
        unbalancedNode.left = movedSubtree;

        updateHeight(unbalancedNode);
        updateHeight(newRoot);
        return newRoot;
    }

    private Node leftRotate(Node unbalancedNode) {
        Node newRoot = unbalancedNode.right;
        Node movedSubtree = newRoot.left;

        newRoot.left = unbalancedNode;
        unbalancedNode.right = movedSubtree;

        updateHeight(unbalancedNode);
        updateHeight(newRoot);
        return newRoot;
    }

    private Node insert(Node node, int data) {
        if (node == null) {
            return new Node(data);
        }

        if (data < node.data) {
            node.left = insert(node.left, data);
        } else if (data > node.data) {
            node.right = insert(node.right, data);
        } else {
            return node;
        }

        updateHeight(node);
        int balance = balanceFactor(node);

        // LL case: right rotation
        if (balance > 1 && data < node.left.data) {
            return rightRotate(node);
        }

        // RR case: left rotation
        if (balance < -1 && data > node.right.data) {
            return leftRotate(node);
        }

        // LR case: left rotation, then right rotation
        if (balance > 1 && data > node.left.data) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // RL case: right rotation, then left rotation
        if (balance < -1 && data < node.right.data) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    public void insert(int data) {
        root = insert(root, data);
    }

    private void inorder(Node node) {
        if (node == null) {
            return;
        }

        inorder(node.left);
        System.out.print(node.data + "(bf=" + balanceFactor(node) + ") ");
        inorder(node.right);
    }

    public void printInorder() {
        inorder(root);
        System.out.println();
    }

    public static void main(String[] args) {
        AVLInsertion tree = new AVLInsertion();
        int[] values = {30, 20, 10, 25, 28, 27, 5, 50, 60};

        for (int value : values) {
            tree.insert(value);
        }

        System.out.println("Inorder traversal with balance factors:");
        tree.printInorder();
    }
}
