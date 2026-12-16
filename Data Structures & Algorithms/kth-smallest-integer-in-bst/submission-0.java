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
    public List<Integer> inOrder(TreeNode root){
        if(root==null){
            return new ArrayList<>();
        }
       List<Integer> res= new ArrayList<>();
       res.addAll(inOrder(root.left) );
       res.add(root.val);
       res.addAll(inOrder(root.right));
       return res;
    }
    public int kthSmallest(TreeNode root, int k) {
       List<Integer> l= inOrder(root);
    

    return l.get(k-1);
        }
    }

