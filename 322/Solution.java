// LeetCode 322: Coin Change
// https://leetcode.com/problems/coin-change/description/?envType=problem-list-v2&envId=dynamic-programming

// Bottom-Up Solution with Dynamic Programming
class Solution {
    public int coinChange(int[] coins, int amount) {
        int[] dp = new int [amount+1];
        dp[0] = 0;

        for(int i=1;i<dp.length;i++){
            dp[i] = amount+1;
            for(int coin : coins){
                if(i-coin >= 0){
                    dp[i] = Math.min(dp[i], 1+dp[i-coin]);
                }
            }
        }

        return (dp[amount]==amount+1) ? -1 : dp[amount];
    }
}