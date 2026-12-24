class Solution {
    public int maxSubarraySum(int[] arr, int k) {
        // Code here
        // we want to find the answer of the current problem 
        int maxSum = 0;
        int sum = 0;
        
        for(int i=0;i<k;i++){
            sum += arr[i];
        }
        maxSum = sum;
        
        for(int i=k; i<arr.length;i++){
            sum = sum - arr[i-k] + arr[i];
            maxSum = Math.max(maxSum, sum);
        }
        return maxSum;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna