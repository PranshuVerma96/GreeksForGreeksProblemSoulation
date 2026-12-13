class Solution {
    public Queue<Integer> reverseFirstK(Queue<Integer> q, int k) {
        // code here
        
        // edge case 
        if(k > q.size()){
            return q;
        }
        // create a stack
        Deque<Integer> st = new ArrayDeque<>();
        int n = q.size();
        
        // step 1 first k element to stack se reverse kar do 
        
        for(int i=1; i<=k; i++){
            int element = q.poll();
            st.push(element);
        }
        
        // bas se queue me push karo 
        
        while(!st.isEmpty()){
            int element = st.peek();
            st.pop();
            q.offer(element);
        }
        
        // (n-k) element to q se remove karke q me add karduga
        for(int i = 1; i<=(n-k); i++){
            int element = q.poll();
            
             // uske badd bapas add kar do 
             q.offer(element);
        }
        
       
    //   after that return 
    return q;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna