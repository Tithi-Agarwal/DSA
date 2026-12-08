//1. Two Sum

class Solution {
    public int[] twoSum(int[] nums, int target) 
    {
        int ans[]=new int[2];
        int n=nums.length;
        HashMap<Integer,Integer> mpp=new HashMap<>();
        for(int i=0;i<n;i++)
        {
            int need=target-nums[i];
            if(mpp.containsKey(need))
            {
                ans[0]=mpp.get(need);
                ans[1]=i;
                return ans;
            }
            mpp.put(nums[i],i);
        }
        return ans;
        
    }
}
