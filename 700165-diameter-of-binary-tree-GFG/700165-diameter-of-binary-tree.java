/*Structure of binary tree Node
class Node {
    int data;
    Node left;
    Node right;
    Node(int data) {
        this.data = data;
        left = right = null;
    }
};*/

class Solution {
    public int height(Node root){
        if(root == null){
            return 0;
        }
        int leftHeight = height(root.left);
        int rightHeight = height(root.right);
        
        return 1 + Math.max(leftHeight , rightHeight);
    }
    public int diameter(Node root) {
        // code here
        // first check base case 
        if(root == null){
            return 0;
        }
        
        // first check the left sub tree and right sub tree
        int leftSubTreeAns = diameter(root.left);
        int RightSubTreeAns = diameter(root.right);
        
        // this is combine root node also
        
        int combineAns = (height(root.left) - 1 ) + 2 +  (height(root.right)-1);
        
        int ans = Math.max(leftSubTreeAns,Math.max(RightSubTreeAns,combineAns));
        
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna