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
    class Pair {
    TreeNode node;
    int maxSoFar;

    Pair(TreeNode node, int maxSoFar) {
        this.node = node;
        this.maxSoFar = maxSoFar;
    }
}
    public int goodNodes(TreeNode root) {
        
        Deque<Pair> q= new ArrayDeque<>();
        if(root ==null){
            return 0;
        }
                int maxSoFar=root.val;

        q.push(new Pair(root,maxSoFar));
        int res=0;
        while(!q.isEmpty()){
            Pair cur=q.pop();
            
                if(cur.node.val>=cur.maxSoFar){
                res++;
                cur.maxSoFar=cur.node.val;
                }
                             if(cur.node.right!=null){

                q.push(new Pair(cur.node.right,cur.maxSoFar));}
            
             if(cur.node.left!=null){
                 q.push(new Pair(cur.node.left,cur.maxSoFar));

            }
            }
                  return res;



        }
        
    }

