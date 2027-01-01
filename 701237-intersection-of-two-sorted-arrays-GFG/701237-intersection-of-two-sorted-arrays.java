class Solution {
  static ArrayList<Integer> intersection(int arr1[], int arr2[]) {
    // code here
    ArrayList<Integer> ans = new ArrayList<>();

    int j = 0;

    int i = 0;

    while (i < arr1.length && j < arr2.length) {
      // ager dono barabar he to push kar do
     if (arr1[i] == arr2[j]) {
         if (ans.isEmpty() || ans.get(ans.size() - 1) != arr1[i]) {
             ans.add(arr1[i]);
         }
         i++;
         j++;
     }
      else if (arr1[i] < arr2[j]) {
        // iska matlab second element bada he
        i++;
      } else if (arr1[i] > arr2[j]) {
        // isaka matlab arr1 ka element bada he is liy j ko bada do
        j++;
      }
    }

    return ans;
  }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna