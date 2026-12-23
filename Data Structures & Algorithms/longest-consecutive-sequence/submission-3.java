class Solution {
    public int longestConsecutive(int[] nums) {
        int res = 0;
        Set<Integer> st = new HashSet<>();
        for(int num : nums) st.add(num);

        for(int num : st){

            if (!st.contains(num - 1)) {
                int curr = num;
                int count = 1;
                while(st.contains(curr + 1)){
                    count++;
                    curr++;
                }
                res = Math.max(res, count);
            }
        }
        return res;
    }
}
