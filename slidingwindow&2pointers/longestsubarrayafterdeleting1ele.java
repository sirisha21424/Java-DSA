class Solution {
    public int longestSubarray(int[] nums) {
        int n=nums.length;
        int j=0;
        int ones=0;
        int maxlen=Integer.MIN_VALUE;
        int zeros=0;
        for(int i=0;i<n;i++)
        {   if(nums[i]==0)
            {   zeros++;
            }
            else
            {   ones++;
            }
            while(zeros>1)
            {   if(nums[j]==0)
                {   zeros--;
                }
                j++;
            }
            maxlen=Math.max(maxlen,i-j+1);
        }
        if(ones==n)
            return n-1;
        return maxlen-1;
        
    }
}