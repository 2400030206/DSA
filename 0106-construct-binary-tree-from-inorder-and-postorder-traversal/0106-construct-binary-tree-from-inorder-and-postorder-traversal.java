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
    HashMap<Integer,Integer>map=new HashMap<>();
     int  pindex;
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        for(int i=0;i<inorder.length;i++){
            map.put(inorder[i],i);
        }
        pindex = postorder.length - 1;
        return build(postorder,0,inorder.length-1);
    }
    public TreeNode build(int[] postorder,int start,int end){
        if(start>end){
                return null;
             }
        TreeNode root=new TreeNode(postorder[pindex--]);
       int index=map.get(root.val);
      
             

       

root.right = build(postorder, index + 1, end);
root.left = build(postorder, start, index - 1);
        return root;
        
    }
}