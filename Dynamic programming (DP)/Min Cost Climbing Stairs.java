// 1. Only Recursion (Brute Force)
// Time Complexity: O(2^n)
// Space Complexity: O(n)

class Solution {

    private int minCost(int stair, int n, int[] cost) {

        if (stair >= n) return 0;

        return cost[stair] + Math.min(
            minCost(stair + 1, n, cost),
            minCost(stair + 2, n, cost)
        );
    }

    public int minCostClimbingStairs(int[] cost) {

        int minCostStartFromZero = minCost(0, cost.length, cost);
        int minCostStartFromOne = minCost(1, cost.length, cost);

        return Math.min(minCostStartFromZero, minCostStartFromOne);
    }
}


// 2. Top-Down (Memoization)
// Time Complexity: O(n)
// Space Complexity: O(n)

import java.util.Arrays;

class Solution {

    private int minCost(int stair, int n, int[] cost, int[] DP) {

        if (stair >= n) return 0;

        if (DP[stair] != -1) return DP[stair];

        DP[stair] = cost[stair] + Math.min(
            minCost(stair + 1, n, cost, DP),
            minCost(stair + 2, n, cost, DP)
        );

        return DP[stair];
    }

    public int minCostClimbingStairs(int[] cost) {

        int[] DP = new int[cost.length];

        Arrays.fill(DP, -1);

        int minCostStartFromZero = minCost(0, cost.length, cost, DP);
        int minCostStartFromOne = DP[1];

        return Math.min(minCostStartFromZero, minCostStartFromOne);
    }
}


// 3. Bottom-Up (Tabulation)
// Time Complexity: O(n)
// Space Complexity: O(n)

class Solution {

    private int minCost(int n, int[] cost, int[] DP) {

        DP[n] = 0;
        DP[n + 1] = 0;

        for (int i = n - 1; i >= 0; i--) {

            DP[i] = Math.min(DP[i + 1], DP[i + 2]) + cost[i];
        }

        return DP[0];
    }

    public int minCostClimbingStairs(int[] cost) {

        int[] DP = new int[cost.length + 2];

        int minCostStartFromZero = minCost(cost.length, cost, DP);
        int minCostStartFromOne = DP[1];

        return Math.min(minCostStartFromZero, minCostStartFromOne);
    }
}


// 4. Space Optimization
// Time Complexity: O(n)
// Space Complexity: O(1)

class Solution {

    private int minCost(int n, int[] cost, int[] DP) {

        DP[0] = 0;
        DP[1] = 0;

        for (int i = n - 1; i >= 0; i--) {

            // Shifting
            DP[2] = DP[1];
            DP[1] = DP[0];

            DP[0] = cost[i] + Math.min(DP[1], DP[2]);
        }

        return DP[0];
    }

    public int minCostClimbingStairs(int[] cost) {

        int[] DP = new int[3];

        int minCostStartFromZero = minCost(cost.length, cost, DP);
        int minCostStartFromOne = DP[1];

        return Math.min(minCostStartFromZero, minCostStartFromOne);
    }
}
