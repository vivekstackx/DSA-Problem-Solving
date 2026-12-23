// DP :) Recursive -> Top Down -> Bottom Up -> Space Optimization
// Count Ways to Climb N Stairs (1, 2 or 3 Steps)


//====================== Recursive Approach (Brute Force Recursion) ======================

// Time Complexity  : O(3^n)
// Space Complexity : O(n)

class Solution {

    private static int climbing(int stair, int n) {

        if (n == 0) return 0;
        if (stair == n) return 1;
        if (stair > n) return 0;

        return climbing(stair + 1, n)
             + climbing(stair + 2, n)
             + climbing(stair + 3, n);
    }

    static int countWays(int n) {
        return climbing(0, n);
    }
}


//====================== Top Down Approach (Memoization) ======================

// Time Complexity  : O(n)
// Space Complexity : O(n)

class Solution {

    private static int climbing(int stair, int n, int[] DP) {

        if (n == 0) return 0;
        if (stair == n) return 1;
        if (stair > n) return 0;

        if (DP[stair] != -1) return DP[stair];

        DP[stair] = climbing(stair + 1, n, DP)
                  + climbing(stair + 2, n, DP)
                  + climbing(stair + 3, n, DP);

        return DP[stair];
    }

    static int countWays(int n) {

        int[] DP = new int[n];
        Arrays.fill(DP, -1);

        return climbing(0, n, DP);
    }
}


//====================== Bottom Up Approach (Tabulation) ======================

// Time Complexity  : O(n)
// Space Complexity : O(n)

class Solution {

    private static int climbing(int stair) {

        if (stair == 1) return 1;
        if (stair == 2) return 2;

        int[] DP = new int[stair];

        DP[stair - 1] = 1;
        DP[stair - 2] = 2;
        DP[stair - 3] = 4;

        for (int i = stair - 4; i >= 0; i--) {

            DP[i] = DP[i + 1] + DP[i + 2] + DP[i + 3];
        }

        return DP[0];
    }

    static int countWays(int n) {
        return climbing(n);
    }
}


//====================== Space Optimization Approach ======================

// Time Complexity  : O(n)
// Space Complexity : O(1)

class Solution {

    private static int climbing(int stair) {

        if (stair == 1) return 1;
        if (stair == 2) return 2;

        int[] DP = new int[4];

        DP[0] = 4;
        DP[1] = 2;
        DP[2] = 1;
        DP[3] = 1;

        while (stair > 3) {

            DP[3] = DP[2];
            DP[2] = DP[1];
            DP[1] = DP[0];

            DP[0] = DP[1] + DP[2] + DP[3];

            stair--;
        }

        return DP[0];
    }

    static int countWays(int n) {
        return climbing(n);
    }
}
