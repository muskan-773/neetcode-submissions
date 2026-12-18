class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] res = new int[n-k+1];
        Deque<Integer> q = new LinkedList<>();
        int i = 0, j = 0;

        while(j < n){
            while(!q.isEmpty() && nums[q.getLast()] < nums[j]){
                q.removeLast();
            }
            q.addLast(j);
        

            if(i > q.getFirst()) q.removeFirst();

            if((j+1) >= k) {
                res[i] = nums[q.getFirst()];
                i++;
            }
            j++;
        }
        return res;
    }
}
