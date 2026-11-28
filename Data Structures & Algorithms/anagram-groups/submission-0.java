class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String , List<String>> mp = new HashMap<>();
        for (String s : strs) {
            char[] arr = s.toCharArray();
            Arrays.sort(arr);
            // Wapas String mein key banao
            String key = new String(arr);

            // Iska matlab: agar key map mein nahi hai toh nayi ArrayList banao, aur usme original word add kar do!

            mp.putIfAbsent(key, new ArrayList<>()); 
            
            mp.get(key).add(s);
        }
        return new ArrayList<>(mp.values());
    }
}
