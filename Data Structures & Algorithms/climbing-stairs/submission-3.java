class Solution {
    int[] dp;
    public int climbStairs(int n) {
        // top down(memo)
        dp = new int[n];
        Arrays.fill(dp,-1);
        return dfs(n,0);
    }
    private int dfs(int n, int i)
    {
        if(i > n) return 0;
        else if(i == n) return 1;
        if(dp[i] != -1) return dp[i];
        return dp[i] = dfs(n,i+1) + dfs(n,i+2);
    }
}
