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
    public List<List<Integer>> levelOrder(TreeNode root) {
        Queue<TreeNode> q= new ArrayDeque<>();
        if(root ==null){
            return new ArrayList<>();
        }
        List<List<Integer>> res= new ArrayList<>();
        q.offer(root);
        while(!q.isEmpty()){
            int size=q.size();
              List<Integer> items= new ArrayList<>();
            for(int i=0;i<size;i++){
                TreeNode cur=q.poll();
                items.add(cur.val);
            if(cur.left!=null){
                q.offer(cur.left);
            }
            if(cur.right!=null){
                q.offer(cur.right);
            }
            }
            res.add(items);
           
        }
        return res;
    }
}
