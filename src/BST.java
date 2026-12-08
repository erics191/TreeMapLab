
public class BST {
    private static class Node {
        int value;
        Node left;
        Node right;

        Node(int value) {
            this.value = value;
        }
    }

    private Node root;

    public void Insert(int value) {
        root = Insert(root, value);
    }

    private Node Insert(Node node, int value) {
        if (node == null) {
            return new Node(value);
        }
        if (value < node.value) {
            node.left = Insert(node.left, value);
        } else if (value > node.value) {
            node.right = Insert(node.right, value);
        }
        return node;
    }

    public void Find(int value) {
        Node current = root;

        while (current != null) {
            if (value == current.value) {
                return;
            } else if (value < current.value) {
                current = current.left;
            } else {
                current = current.right;
            }
        }

    }
}
