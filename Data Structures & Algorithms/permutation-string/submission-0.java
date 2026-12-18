class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int[] f1 = new int[26];
        int[] f2 = new int[26];

        if(s1.length() > s2.length()) return false;

        for(int i = 0;i < s1.length();i++){
            f1[s1.charAt(i) - 'a']++;
        }
        int k = s1.length();

        for(int j = 0;j < k;j++){
            f2[s2.charAt(j) - 'a']++;
        }
        if(Arrays.equals(f1,f2)) return true;

        for(int i = k;i < s2.length();i++){
            f2[s2.charAt(i - k) - 'a']--;
            f2[s2.charAt(i) - 'a']++;

            if(Arrays.equals(f1,f2)) return true;
        }

        return false;
    }
}
