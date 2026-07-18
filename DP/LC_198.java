package DP;
class LC_198 {
    public int rob(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n + 1];
        dp[0] = 0;          // 0 houses
        dp[1] = nums[0];    // First house

        for (int i = 2; i <= n; i++) {
            //1. Don't rob current house
            //2. Rob current house
            dp[i] = Math.max(dp[i - 1], nums[i - 1] + dp[i - 2]);
        }
        return dp[n];
    }
}

