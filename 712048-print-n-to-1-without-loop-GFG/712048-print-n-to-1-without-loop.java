class Solution {
    public void printNos(int n) {
        // Base case: stop recursion when n reaches 0
        if (n <= 0) {
            return;
        }

        // Print the current number followed by a space
        System.out.print(n + " ");

        // Recursive call with n - 1
        printNos(n - 1);
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna