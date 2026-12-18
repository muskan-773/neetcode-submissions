
class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {

        int n = nums.length;

        int[] res = new int[n - k + 1];

        Deque<Integer> q = new LinkedList<>();

        int i = 0;
        int j = 0;

        while (j < n) {

            // Step 1: Remove smaller elements from LAST
            while (!q.isEmpty() &&
                   nums[q.getLast()] < nums[j]) {

                q.removeLast();
            }

            // Step 2: Add current index at LAST
            q.addLast(j);

            // Step 3: Remove expired index from FIRST
            if (!q.isEmpty() && q.getFirst() < i) {
                q.removeFirst();
            }

            // Step 4: Store maximum
            if (j + 1 >= k) {

                res[i] = nums[q.getFirst()];

                i++;
            }

            j++;
        }

        return res;
    }
}
