class Solution {
    public double new21Game(int n, int k, int maxPts) {
        
        if (k == 0 || n >= k - 1 + maxPts) {
            return 1.0;
        }

        double[] dp = new double[n + 1];
        double windowSum = 0.0;

        for (int i = k; i <= n; i++) {
            dp[i] = 1.0;
            windowSum += dp[i];
        }
        for (int i = k - 1; i >= 0; i--) {
            dp[i] = windowSum / maxPts;

            double outgoing = (i + maxPts <= n) ? dp[i + maxPts] : 0.0;
            windowSum += dp[i] - outgoing;
        }

        return dp[0];
    }
}