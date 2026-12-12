
class myQueue {

    Deque<Integer> str = new ArrayDeque<>();

    // Insert element
    void enqueue(int x) {
        str.push(x);
    }

    // Remove front element
    void dequeue() {

        if (str.isEmpty()) {
            return;
        }

        int x = str.pop();

        if (str.isEmpty()) {
            return;
        }

        dequeue();

        str.push(x);
    }

    // Return front element
    int front() {

        if (str.isEmpty()) {
            return -1;
        }

        int x = str.pop();

        if (str.isEmpty()) {
            str.push(x);
            return x;
        }

        int ans = front();

        str.push(x);

        return ans;
    }

    // Return size
    int size() {
        return str.size();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna