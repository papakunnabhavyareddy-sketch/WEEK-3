import java.util.ArrayDeque;
import java.util.Queue;

class Jump Game III {
    public boolean canReach(int[] arr, int start) {
        int n = arr.length;
        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(start);

        while (!queue.isEmpty()) {
            int curr = queue.poll();

          
            if (curr < 0 || curr >= n || arr[curr] < 0) {
                continue;
            }


            if (arr[curr] == 0) {
                return true;
            }

            int jump = arr[curr];
            // Mark as visited by negating the value
            arr[curr] = -jump;

            queue.offer(curr + jump);
            queue.offer(curr - jump);
        }

        return false;
    }
}