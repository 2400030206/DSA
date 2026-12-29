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
    public void flatten(TreeNode root) {
        TreeNode cur=root;
        while(cur!=null){
            if(cur.left!=null){
            TreeNode temp=cur.right;
            cur.right=cur.left;
            cur.left=null;
            TreeNode rightmost=getrightmost(cur.right);
            rightmost.right=temp;
        }
        cur=cur.right;
        }
    }
    public static TreeNode getrightmost(TreeNode root){
        while(root.right!=null){
            root=root.right;
        }
        return root;
    }

}