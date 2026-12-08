class Solution {
    public int[] runningSum(int[] nums) {
        int l=nums.length;
        int ar[]=new int[l];
        int s=nums[0];
        ar[0]=s;
        for(int i=1;i<l;i++)
        {
            s=s+nums[i];
            ar[i]=s;
        }
        return ar;

    }
}