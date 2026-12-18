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
    int preIndex=0;
        Map<Integer, Integer> map = new HashMap<>();
          public TreeNode buildTree(int[] preorder, int[] inorder) {
        for(int i=0;i<inorder.length;i++){
            map.put(inorder[i],i);
            }
        int l=0;
        int r=inorder.length-1;
        return dfs(preorder,l,r);
                   


        }

    public TreeNode dfs(int []preorder,int l,int r){
        if(l>r){
          return null;
        }
        int rootVal=preorder[preIndex];
        preIndex++;
        int mid= map.get(rootVal);
        TreeNode root= new TreeNode(rootVal);
        root.left=dfs(preorder,l,mid-1);
        root.right=dfs(preorder,mid+1,r);
        return root;
    }
  
    }
