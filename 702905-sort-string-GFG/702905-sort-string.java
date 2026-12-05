class Solution {
    public String sortString(String s) {
        // code here
       char [] arr = s.toCharArray();
       
       Arrays.sort(arr);
       
       return new String(arr);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna