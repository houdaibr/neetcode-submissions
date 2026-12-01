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
    public boolean isSameTree(TreeNode p,TreeNode q){
        if(p==null || q==null){
            return p==q;
        }
        return p.val==q.val && isSameTree(p.left,q.left)&& isSameTree(p.right,q.right);
    } 
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if( subRoot==null){
            return true;
        }  if(root==null ){
            return false;
        } 
        Deque<TreeNode> q= new ArrayDeque<>();
        q.push(root);
        while(!q.isEmpty()){
            TreeNode cur=q.poll();
            if(isSameTree(cur,subRoot)){
                return true;
            };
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
