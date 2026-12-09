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
    int preidx = 0;
    TreeNode Create(int start,int end , int [] inorder,int [] preorder){
       if(start>end) return null;

       int val = preorder[preidx++];
       TreeNode root = new TreeNode(val);

       int pos = start;
       while(inorder[pos]!=val){
        pos++;
       }

      root.left= Create(start,pos-1,inorder,preorder);
      root.right = Create(pos+1,end,inorder,preorder);

      return root;
    }
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        return Create(0,inorder.length-1,inorder,preorder);
    }
}