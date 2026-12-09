class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        int l=1;
        int max=Integer.MIN_VALUE;
        if(bloomDay.length<(long)m*k)
        {
            return -1;
        }
        for(int i:bloomDay)
        {
            max=Math.max(max,i);
        }
        int r=max;
        int ans=-1;
        while(l<=r)
        {
            int mid=l+(r-l)/2;
            int bo=0;
            int ad=0;
            for(int d:bloomDay)
            {
                if(d<=mid)
                {
                    ad++;
                    if(ad==k)
                    {
                        bo++;
                        ad=0;
                    }
                }
                else
                {
                    ad=0;
                }
            }
                if(bo>=m)
                {
                    ans=mid;
                    r=mid-1;
                }
                else
                {
                    l=mid+1;
                }
            }
        
        return ans;
    }
}