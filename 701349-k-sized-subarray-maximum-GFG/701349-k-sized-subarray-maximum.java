
class Solution {
    public ArrayList<Integer> maxOfSubarrays(int[] arr, int k) {

        // ArrayList to store maximum element of every window
        ArrayList<Integer> list = new ArrayList<>();

        // Deque will store indexes, not array elements
        Deque<Integer> dq = new ArrayDeque<>();

        // Calculate length of the array
        int n = arr.length;

        // Step 1: Process the first window of size k
        for (int i = 0; i < k; i++) {

            // Before inserting current index, check from right to left
            // Remove all smaller elements because they cannot be maximum
            while (!dq.isEmpty() && arr[dq.peekLast()] < arr[i]) {
                dq.pollLast();
            }

            // Insert current index at the back of Deque
            dq.offerLast(i);
        }

        // Step 2: Get maximum of the first window
        // Front of Deque always contains the index of maximum element
        list.add(arr[dq.peekFirst()]);

        // Step 3: Process remaining windows
        for (int i = k; i < n; i++) {

            // Remove expired indexes that are outside the current window
            // Current window starts from (i - k + 1)
            while (!dq.isEmpty() && dq.peekFirst() <= i - k) {
                dq.pollFirst();
            }

            // Remove smaller elements from the back
            // They cannot become maximum while current element exists
            while (!dq.isEmpty() && arr[dq.peekLast()] < arr[i]) {
                dq.pollLast();
            }

            // Insert current index at the back
            dq.offerLast(i);

            // Front contains the maximum element's index
            // Add maximum value to the answer list
            list.add(arr[dq.peekFirst()]);
        }

        // Step 4: Return maximum elements of all windows
        return list;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna