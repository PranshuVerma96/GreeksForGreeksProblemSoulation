class Solution {
    public static void reverseHelper(Queue<Integer> q){
        // base case
        
        if(q.isEmpty()){
            return;
        }
        
        // ek case me solve karuga 
        int frontElement = q.poll();
        reverseHelper(q);
        
        // jab main recursive call se wapas a rah u to 
        q.offer(frontElement);
        
    }
    public void reverseQueue(Queue<Integer> q) {
        reverseHelper(q);
        
        
    //     // code here
    //     Deque<Integer> st= new ArrayDeque<>();
        
    //     while(!q.isEmpty()){
    //         // inset all element in to the stack 
    //         st.push(q.poll());
    //     }
        
    // //  uske baad queue me vapas insert kar do 
    //     while(!st.isEmpty()){
    //         q.offer(st.pop());
    //     }
     }
   }

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna