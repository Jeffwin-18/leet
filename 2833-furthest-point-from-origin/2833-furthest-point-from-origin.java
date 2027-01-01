class Solution {
    public int furthestDistanceFromOrigin(String moves) {
        int l=moves.length();
        int l1=0;
        int r1=0;
        int a=0;
        for(int i=0;i<l;i++)
        {
            char c=moves.charAt(i);
            if(c=='L')
            {
                l1++;
            }
            else if(c=='R')
            {
                r1++;
            }
            else if(c=='_')
            {
                a++;
            }
        }
        if(l1==r1)
        {
            l1=l1+a;
        }
        else if(l1>r1)
        {
            l1+=a;
        }
        else
        {
            r1+=a;
        }
        return Math.abs(l1-r1);
    }
}