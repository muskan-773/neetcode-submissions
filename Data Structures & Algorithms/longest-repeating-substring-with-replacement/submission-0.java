
class Solution {
    public int characterReplacement(String s, int k) {

        int i = 0;
        int maxF = 0;
        int res = 0;

        int freq[] = new int[26];

        for (int j = 0; j < s.length(); j++) {

            freq[s.charAt(j) - 'A']++;

            maxF = Math.max(maxF,
                    freq[s.charAt(j) - 'A']);

            while ((j - i + 1 - maxF) > k) {

                freq[s.charAt(i) - 'A']--;
                i++;
            }

            int windowLen = j - i + 1;

            res = Math.max(windowLen, res);
        }

        return res;
    }
}
