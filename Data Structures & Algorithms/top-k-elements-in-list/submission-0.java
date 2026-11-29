class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> mp = new HashMap<>();

        for (int num : nums) {
            mp.put(num, mp.getOrDefault(num, 0) + 1);
        }

        List<int[]> arr = new ArrayList<>();

        for (int key : mp.keySet()) {
            int freq = mp.get(key);
            arr.add(new int[]{key, freq});
        }

        arr.sort((a, b) -> b[1] - a[1]);

        int[] res = new int[k];

        for (int i = 0; i < k; i++) {
            res[i] = arr.get(i)[0];
        }

        return res;
    }
}