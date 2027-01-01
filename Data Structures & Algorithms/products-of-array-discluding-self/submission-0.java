class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int zerocount = 0;
        int prod = 1;
        int[] ans = new int[n];
        for(int num : nums)
        {
            if(num == 0) zerocount ++;
            else prod *= num;
        }
        if(zerocount > 1) return ans; 
        for(int i=0;i<n;i++)
        {
            if(zerocount == 0) ans[i] = prod/nums[i];
            else 
            {
                ans[i] = (nums[i] == 0) ? prod : 0;
            }
        }
        return ans;
    }
}  
