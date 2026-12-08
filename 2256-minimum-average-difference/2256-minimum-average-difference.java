class Solution {
    public int minimumAverageDifference(int[] nums) {
       long min=Long.MAX_VALUE;
       long[] prefix=new long[nums.length];
       prefix[0]=nums[0];
       for(int i=1;i<nums.length;i++)
       {
        prefix[i]=prefix[i-1]+nums[i];
       }
       int ans=-1;
       int n=nums.length;
       for(int i=0;i<prefix.length;i++)
       {
        
        long val=prefix[i]/(i+1);
        long g=0;
        if(i<n-1)
            g=(prefix[n-1]-prefix[i])/(n-i-1);
        long f=Math.abs(val-g);
        if(f<min)
        {
            min=f;
            ans=i;
        }
       }
       return ans;
    }
}