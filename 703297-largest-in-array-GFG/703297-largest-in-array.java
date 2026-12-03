class Solution {
    public static int largest(int[] arr) {
        // code here
        // first of all inlitze the variable inlitize with array first element 
        // after then compare then all element of the array 
        
        int max = arr[0];
        for(int i=0; i<arr.length; i++){
            if(arr[i] >max){
                max = arr[i];
               
            }
            
        }
        return max;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna