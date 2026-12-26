// LeetCode 746 - Min Cost Climbing Stairs
// Approach: Top to Bottom (Reverse Direction)


// 1. Only Recursion (Brute Force)
// Time Complexity: O(2^n)
// Space Complexity: O(n)

class Solution {

    private int minCost(int stair, int[] cost) {

        if (stair <= 1) return 0;

        return Math.min(
            minCost(stair - 1, cost) + cost[stair - 1],
            minCost(stair - 2, cost) + cost[stair - 2]
        );
    }

    public int minCostClimbingStairs(int[] cost) {

        return minCost(cost.length, cost);
    }
}


// 2. Top-Down (Memoization)
// Time Complexity: O(n)
// Space Complexity: O(n)

import java.util.Arrays;

class Solution {

    private int minCost(int stair, int[] cost, int[] DP) {

        if (stair <= 1) return 0;

        if (DP[stair] != -1) return DP[stair];

        DP[stair] = Math.min(
            minCost(stair - 1, cost, DP) + cost[stair - 1],
            minCost(stair - 2, cost, DP) + cost[stair - 2]
        );

        return DP[stair];
    }

    public int minCostClimbingStairs(int[] cost) {

        int[] DP = new int[cost.length + 1];

        Arrays.fill(DP, -1);

        return minCost(cost.length, cost, DP);
    }
}


// 3. Bottom-Up (Tabulation)
// Time Complexity: O(n)
// Space Complexity: O(n)

class Solution {

    private int minCost(int n, int[] cost) {

        int[] DP = new int[n + 1];

        DP[0] = 0;
        DP[1] = 0;

        for (int i = 2; i <= n; i++) {

            DP[i] = Math.min(
                DP[i - 1] + cost[i - 1],
                DP[i - 2] + cost[i - 2]
            );
        }

        return DP[n];
    }

    public int minCostClimbingStairs(int[] cost) {

        return minCost(cost.length, cost);
    }
}


// 4. Space Optimization
// Time Complexity: O(n)
// Space Complexity: O(1)

class Solution {

    private int minCost(int n, int[] cost) {

        int[] DP = new int[3];

        DP[1] = 0;
        DP[2] = 0;

        for (int i = 2; i <= n; i++) {

            // Shifting
            DP[0] = DP[1];
            DP[1] = DP[2];

            DP[2] = Math.min(
                DP[0] + cost[i - 2],
                DP[1] + cost[i - 1]
            );
        }

        return DP[2];
    }

    public int minCostClimbingStairs(int[] cost) {

        return minCost(cost.length, cost);
    }
}
