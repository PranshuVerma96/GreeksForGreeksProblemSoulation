/*  Binary Tree Node Structure
class Node
{
    int data;
    Node left, right;

    Node(int item)
    {
        data = item;
        left = right = null;
    }
}
*/
class Solution {
    public static int maxLevel(Node root) {
        // code here
        // base case 
        if(root == null){
            return 0;
        }
        
        // left se check karo using recursion 
        int leftSubTreekaAns = maxLevel(root.left);
        
        // find out height right using recursion 
        int rightSubTreekaAns = maxLevel(root.right);
        
        // root node to sub me he sabli hogi 
        return 1 + Math.max(leftSubTreekaAns , rightSubTreekaAns);
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna