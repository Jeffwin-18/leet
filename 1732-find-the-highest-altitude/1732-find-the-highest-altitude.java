class Solution {
    public int largestAltitude(int[] gain) {
        int s=0;
        int max=0;
        int l=gain.length;
        for(int i=0;i<l;i++)
        {
            s=s+gain[i];
            if(s>max)
            {
                max=s;
            }
        }
        return max;
    }
}