class Solution {
    int[] dp;
    public int rob(int[] nums) {
        // top down - memoization
        int n = nums.length;
        dp = new int[n];
        Arrays.fill(dp,-1);
        return dfs(nums,0);
    }
    private int dfs(int[] nums,int i)
    {
        int n = nums.length;
        if(i >= n) return 0;
        if(dp[i] != -1) return dp[i];
        return dp[i] = Math.max(nums[i]+dfs(nums,i+2),dfs(nums,i+1));
    }
}
