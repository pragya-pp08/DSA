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
    public List<Integer>postorderTraversal(TreeNode root) {
        ArrayList<Integer>List=new ArrayList<>();
        fun(root,List);
        return List;
    }
    public void fun(TreeNode node, ArrayList<Integer>List){
        if(node==null){
            return;
        }
        fun(node.left,List);
        fun(node.right,List);
        List.add(node.val);
        return;
    }
}