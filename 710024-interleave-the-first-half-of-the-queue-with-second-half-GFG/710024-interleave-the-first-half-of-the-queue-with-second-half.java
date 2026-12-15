class Solution {
  public void rearrangeQueue(Queue<Integer> q) {
    // code here
    
    // according to recommdation 
    Deque<Integer> q2 = new LinkedList<>();
    
    // first calculate the size of queue 
    int size = q.size();
    
    for(int i=1; i<=size/2; i++){
        int element = q.poll();
        q2.offer(element);
    }
    
    // ab appke queue to part me divide ho gaye he 
    
    // now you have to time insert the element from first half and seond half
    
    for(int i=1; i<=size/2; i++){
        // insert the q2 element in the queue
        
        q.offer(q2.poll());
        // inser tthe second half in the queue
        q.offer(q.poll());
    }
    
    
    
    /*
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
    */
  }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna