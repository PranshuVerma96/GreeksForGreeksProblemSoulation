class Solution {
  public int minStepToReachTarget(int knightPos[], int targetPos[], int n) {
    // code here

    int[] dx = {-2, -2, -1, -1, 1, 1, 2, 2};
    int[] dy = {-1, 1, -2, 2, -2, 2, -1, 1};

    // inputs are in 1 based index covet 0 based indexing
    int startX = knightPos[0] - 1;
    int startY = knightPos[1] - 1;

    // for target
    int targetX = targetPos[0] - 1;
    int targetY = targetPos[1] - 1;

    // inital state

    Deque<int[]> q = new ArrayDeque<>();

    // int []  1st integer -> newX
    // int [] 2nd integer ->newY ,
    // 3red Integer ->step

    boolean[][] visited = new boolean[n][n];
    q.offer(new int[]{startX, startY, 0});
    visited[startX][startY] = true;

    // main logic
    while (!q.isEmpty()) {
      int[] curr = q.poll();

      int oldX = curr[0];
      int oldY = curr[1];
      int oldStep = curr[2];

      // check old cord front elemet corrdinates
      // are destination cordinates

      if (oldX == targetX && oldY == targetY) {
        return oldStep;
      }
      // if not the target location then try 8 movement

      for (int i = 0; i < 8; i++) {
        int newX = oldX + dx[i];
        int newY = oldY + dy[i];

        // check new corrdinates are save to move or not
        if (newX >= 0 && newY >= 0 && newX < n && newY < n &&
            !visited[newX][newY]) {
          q.offer(new int[]{newX, newY, oldStep + 1});
          visited[newX][newY] = true;
        }
      }
    }
    // basie jaurat nahi padegi but step return 
    return -1;
  }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna