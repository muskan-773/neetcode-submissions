class Solution {
    public int maxArea(int[] ht) {
        int res = 0;
        int i = 0, j = ht.length - 1;

        while(i < j){
            int height = Math.min(ht[i],ht[j]);
            int width = j - i;
            int area = height * width;

            res = Math.max(res, area);

            if(ht[i] <= ht[j]) i++; //We move the pointer at the shorter height because it limits the amount of water the container can hold. Moving it gives us a chance to find a taller line and increase the area.
            else j--;
        }
        return res;
    }
}
