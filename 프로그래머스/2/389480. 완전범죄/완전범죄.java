import java.util.Arrays;

class Solution {

    private static final int INF = 1_000_000;

    public int solution(int[][] info, int n, int m) {
        int[] dp = new int[m];
        Arrays.fill(dp, INF);
        dp[0] = 0;

        for (int[] item : info) {
            int traceA = item[0];
            int traceB = item[1];

            int[] nextDp = new int[m];
            Arrays.fill(nextDp, INF);

            for (int b = 0; b < m; b++) {
                if (dp[b] >= n) {
                    continue;
                }

                if (dp[b] + traceA < n) {
                    nextDp[b] = Math.min(nextDp[b], dp[b] + traceA);
                }

                if (b + traceB < m) {
                    nextDp[b + traceB] = Math.min(nextDp[b + traceB], dp[b]);
                }
            }

            dp = nextDp;
        }

        int minA = INF;
        for (int b = 0; b < m; b++) {
            if (dp[b] < minA) {
                minA = dp[b];
            }
        }

        return (minA < n) ? minA : -1;
    }
}