// /**
//  * Definition for a binary tree node.
//  * public class TreeNode {
//  *     int val;
//  *     TreeNode left;
//  *     TreeNode right;
//  *     TreeNode() {}
//  *     TreeNode(int val) { this.val = val; }
//  *     TreeNode(int val, TreeNode left, TreeNode right) {
//  *         this.val = val;
//  *         this.left = left;
//  *         this.right = right;
//  *     }
//  * }
//  */
// class Solution {
//     public int height(TreeNode root){
//         if(root == null){
//             return 0;
//         }
//         // find the left sub tree depth 
//         int LeftSTree = height(root.left);
//         int RightSTree = height(root.right);

//         return 1 + Math.max(LeftSTree , RightSTree);
//     }
//     public int diameterOfBinaryTree(TreeNode root) {

//         // base case 
//         if(root == null){
//             return 0;
//         }

//         // I want to search in left sub tree 
//         int LSTAns = diameterOfBinaryTree(root.left);

//         // I want to search in right sub tree
//         int RSTAns = diameterOfBinaryTree(root.right);

//         // exist maybe left and right also
//         // (height(root.left) -1) is left sub tree me edges
//         // (height(root.right) -1) is right sub tree me edges
//         //  2 count edages for root node on both left and right sub tree
//         int combineAns = (height(root.left) -1) + 2 + (height(root.right)-1);

//         // here find out the 

//         int ans = Math.max(LSTAns , Math.max(RSTAns,combineAns));

//         return ans;
        
//     }
// }
class Solution {

    int diameter = 0;

    public int height(TreeNode root) {

        if (root == null) {
            return 0;
        }

        int LeftSTree = height(root.left);
        int RightSTree = height(root.right);

        // Calculate diameter passing through current node
        int combineAns = LeftSTree + RightSTree;

        // Update maximum diameter
        diameter = Math.max(diameter, combineAns);

        // Return height
        return 1 + Math.max(LeftSTree, RightSTree);
    }

    public int diameterOfBinaryTree(TreeNode root) {

        height(root);

        return diameter;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna