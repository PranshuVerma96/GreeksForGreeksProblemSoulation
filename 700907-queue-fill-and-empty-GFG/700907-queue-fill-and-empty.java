import java.util.*;

class Solution {
    public Queue<Integer> fillQ(int[] arr) {
        Queue<Integer> q = new ArrayDeque<>();

        for (int i = 0; i < arr.length; i++) {
            q.offer(arr[i]);
        }

        return q;
    }

    public void emptyQ(Queue<Integer> q) {
        while (!q.isEmpty()) {
            System.out.print(q.poll() + " ");
        }
        System.out.println();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna