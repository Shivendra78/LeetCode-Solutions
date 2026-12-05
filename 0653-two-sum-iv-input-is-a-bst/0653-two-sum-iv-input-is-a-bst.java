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
    public boolean findTarget(TreeNode root, int k) {
        HashSet <Integer> set=new HashSet<>();
        return check(root,k,set);
    }

    public boolean check(TreeNode root,int k,HashSet<Integer>set){
        if(root==null) return false;
        int requiredVal=k-root.val;
        if(set.contains(requiredVal)) return true;
        set.add(root.val);

        return check(root.left,k,set) || check(root.right,k,set);

    }
}