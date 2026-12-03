class Solution {
    public int longestOnes(int[] nums, int k) {
        int n=nums.length;
        int zeros=0;
        int j=0;
        int maxlen=Integer.MIN_VALUE;
        for(int i=0;i<n;i++)
        {   if(nums[i]==0)
            {   zeros++;
            }
            while(zeros>k)
            {   
                if(nums[j]==0)
                {   zeros--;
                }
                j++;
            }
            maxlen=Math.max(maxlen,i-j+1);
        }
        return maxlen;
    }
}