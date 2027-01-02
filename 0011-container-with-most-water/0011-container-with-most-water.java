class Solution {
    public int maxArea(int[] height) {
        // we use the two pointer 
        int left = 0; 
        int right = height.length -1;
        int maxWater = 0;

       while(left < right){
        // find the width 
        int weight = right - left;  
        
        // Minimum height 
        int minHeight = Math.min(height[left], height[right]);

        // current water 
        int currWater = weight * minHeight;

        maxWater = Math.max(maxWater, currWater);

         if (height[left] < height[right]){
            left ++;
         }
         else {
            right--;
         }
        
       }
       return maxWater;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna