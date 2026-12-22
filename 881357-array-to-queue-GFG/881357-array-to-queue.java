class Solution {
    public Queue<Integer> qInsertion(int[] arr) {
        // code here
        Deque<Integer> q = new ArrayDeque<>();
        // int i = arr.length;
        for(int i=0; i<arr.length; i++){
            q.offer(arr[i]);
        }
        return  q;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna