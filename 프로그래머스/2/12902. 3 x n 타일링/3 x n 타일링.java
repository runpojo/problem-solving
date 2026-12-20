class Solution {
    
    private static final int MOD = 1_000_000_007;
    
    public int solution(int n) {
        if (n % 2 != 0) {
            return 0;
        }
        
        long[] dp = new long[n + 1];
        long sum = 0;
        dp[2] = 3;
        
        for (int i = 4; i < n + 1; i += 2) {
            dp[i] = (3 * dp[i - 2] + 2 * sum + 2) % MOD;
            sum = (sum + dp[i - 2]) % MOD;
        }
        
        return (int) dp[n];
    }
}