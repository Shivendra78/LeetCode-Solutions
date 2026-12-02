class Solution {

    public TreeNode buildTree(int[] inorder, int[] postorder) {

        return build(inorder, postorder,
                     0, inorder.length - 1,
                     0, postorder.length - 1);
    }

    public TreeNode build(int[] inorder, int[] postorder,
                          int inStart, int inEnd,
                          int postStart, int postEnd) {

        // Base condition
        if (inStart > inEnd || postStart > postEnd) {
            return null;
        }

        // Last element of postorder is root
        int rootVal = postorder[postEnd];

        TreeNode root = new TreeNode(rootVal);

        // Find root in inorder
        int rootIndex = inStart;

        while (inorder[rootIndex] != rootVal) {
            rootIndex++;
        }

        // Calculate left subtree size
        int leftSize = rootIndex - inStart;

        // Build right subtree FIRST
        root.right = build(inorder, postorder,
                           rootIndex + 1, inEnd,
                           postStart + leftSize, postEnd - 1);

        // Build left subtree
        root.left = build(inorder, postorder,
                          inStart, rootIndex - 1,
                          postStart, postStart + leftSize - 1);

        return root;
    }
}