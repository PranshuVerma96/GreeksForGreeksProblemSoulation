class Solution {
  public ArrayList<Integer> twoSum(int[] arr, int target) {
    // code here
    ArrayList<Integer> list = new ArrayList<>();
    int i = 0;
    int j = arr.length - 1;

    while (i < j) {
      int sum = arr[i] + arr[j];
      if (sum == target) {
        list.add(i + 1);
        list.add(j + 1);
        return list;
      }
      // else isa na sum bada ho
      else if (sum > target) {
        j--;
      } else if (sum < target) {
        i++;
      }
    }
    // ager na match ho to
    list.add(-1);
    list.add(-1);
    return list;
  }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna