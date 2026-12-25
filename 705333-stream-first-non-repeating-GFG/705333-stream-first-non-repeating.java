class Solution {
    public String firstNonRepeating(String s) {

        int[] freq = new int[26];

        Queue<Character> q = new ArrayDeque<>();

        StringBuilder ans = new StringBuilder();

        // Traverse the string
        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            // Step 1: Update frequency
            freq[ch - 'a']++;

            // Step 2: Insert character into queue
            q.offer(ch);

            // Step 3: Remove repeating characters
            while (!q.isEmpty() && freq[q.peek() - 'a'] > 1) {
                q.poll();
            }

            // Step 4: Find first non-repeating character
            if (q.isEmpty()) {
                ans.append('#');
            } else {
                ans.append(q.peek());
            }
        }

        return ans.toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna