class Solution {
  static List<Integer> firstNegInt(int arr[], int k) {
    // code here
    // will store indexes inside the dp
    Deque<Integer> dq = new ArrayDeque<>();
    List<Integer> ans = new ArrayList<>();
    // step 1 process first windwon

    for (int i = 0; i < k; i++) {
      int element = arr[i];
      if (element < 0) {
        // relevent element  - store index of element
        dq.offerLast(i);
      }
    }
    // first k element ko process karna chata hu
    // first window ka ans store karo
    if (dq.size() == 0) {
      ans.add(0);
    } else {
      ans.add(arr[dq.peekFirst()]);
    }

    // step 2 process remaining windwos

    for (int i = k; i < arr.length; i++) {
      // remove and irrelvant element
      while (!dq.isEmpty() && dq.peekFirst() <= i - k) {
        dq.pollFirst();
      }
      // add or include new elements
      int element = arr[i];
      if (element < 0) {
        // relevant element store index of element in dp
        dq.offerLast(i);
      }
      // find or store answer for current window

      if (dq.size() == 0) {
        ans.add(0);
      } else {
        ans.add(arr[dq.peekFirst()]);
      }
    }
  return ans;
}
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna