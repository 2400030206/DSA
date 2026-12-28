/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */

class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        HashMap<TreeNode,TreeNode>parent=new HashMap<>();
        buildparent(root,null,parent);
        HashSet<TreeNode>set=new HashSet<>();
        while(p!=null){
         set.add(p);
         p=parent.get(p);
        }
        while(q!=null){
            if(set.contains(q)){
                return q;
            }
            q=parent.get(q);
        }
        return null;
    }

   void buildparent(TreeNode root,TreeNode parent,HashMap<TreeNode,TreeNode>hm){
    
    if(root==null){
        return;
    }
    hm.put(root,parent);
    buildparent(root.left,root,hm);
    buildparent(root.right,root,hm);
   }
}