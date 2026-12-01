/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        return build(preorder, inorder, 0, 0, inorder.length - 1);
    }

    public TreeNode build(int [] preorder,int[] inorder,int preStart,int inStart,int inEnd){
        if(preStart>=preorder.length || inStart>inEnd){
            return null;
        }
        TreeNode root=new TreeNode(preorder[preStart]);
        int i=inStart;
          while (i <= inEnd && inorder[i] != root.val) {
            i++;
        }
        int leftSize=i-inStart;
        root.left=build(preorder,inorder,preStart+1,inStart,i-1);
        root.right=build(preorder,inorder,preStart+leftSize+1,i+1,inEnd);
        return root;
    }
}