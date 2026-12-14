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
    public Boolean isSameTree(TreeNode p, TreeNode q){
        if(p==null && q==null){
            return true;
        }
        if((p==null && q!=null) ||(q==null && p!=null)){
            return false;
        }
        return p.val==q.val && isSameTree(q.left,p.left) && isSameTree(p.right,q.right) ;
    }
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
          Deque<TreeNode> q= new ArrayDeque<>();
          if(root==null && subRoot!=null){
            return false;
          }
          if(root!=null && subRoot==null){
            return true;
          }
        
          q.push(root);
          while(!q.isEmpty()){
                TreeNode cur=q.pop();
                if(isSameTree(cur,subRoot)){
                    return true;
                }
                if(cur.left!=null){
                    q.push(cur.left);
                }
                if(cur.right!=null){
                    q.push(cur.right);
                }

            }
          
          return false;

    }
}
