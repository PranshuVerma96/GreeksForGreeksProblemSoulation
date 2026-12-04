class Solution {
    public boolean isBinary(String s) {
        // code here
        for(char ch : s.toCharArray()){
            if((ch == '0' || ch == '1')){
               continue;
            }
            else{
                return false;
            }
            
        }
        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna