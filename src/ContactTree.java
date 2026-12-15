public class ContactTree {
    TreeNode root;

    public void insert(Contact contact) {
        root = insert(root, contact);
    }

    private TreeNode insert(TreeNode node, Contact contact) {
        if (node == null)
            return new TreeNode(contact);

        int result = contact.getName().compareTo(node.contact.getName());

        if (result < 0)
            node.left = insert(node.left, contact);
        else if (result > 0)
            node.right = insert(node.right, contact);

        return node;
    }

    public void printInOrder() {
        print(root);
    }

    private void print(TreeNode node) {
        if (node != null) {
            print(node.left);
            System.out.println(node.contact);
            print(node.right);
        }
    }
}
