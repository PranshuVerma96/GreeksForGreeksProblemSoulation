class Solution {
  public void rearrangeQueue(Queue<Integer> q) {
    // code here
    // step 1 divide whole queue in the two part q1 , q2
    Deque<Integer> q1 = new ArrayDeque<>();
    Deque<Integer> q2 = new ArrayDeque<>();

    int size = q.size();

    for (int i = 0; i < size / 2; i++) {

      q2.offer(q.poll());
    }

    // step2 take a element from q2 and insert in the queue

    for (int i = size / 2; i < size; i++) {

      q1.offer(q.poll());
    }

    // step 3 take a element from q1 insert in the queue after that work will be
    // done

    while (!q2.isEmpty() && !q1.isEmpty()) {
      q.offer(q2.poll());
      q.offer(q1.poll());
    }
  }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna