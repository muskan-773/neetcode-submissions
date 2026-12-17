class Solution {
    public int maxArea(int[] ht) {
        int res = 0;
        int i = 0, j = ht.length - 1;

        while(i < j){
            int height = Math.min(ht[i],ht[j]);
            int width = j - i;
            int area = height * width;

            res = Math.max(res, area);

            if(ht[i] <= ht[j]) i++;
            else j--;
        }
        return res;
    }
}
