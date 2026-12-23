// DP :) Recursive -> Top Down -> Bottom Up -> Space Optimization

//====================== Recursive Approach (Brute Force Recursion) ======================

// Time Complexity  : O(2^n)
// Space Complexity : O(n)

class Solution {

    private int climbing(int stair) {

        if (stair == 0) return 1;
        if (stair < 0) return 0;

        return climbing(stair - 1) + climbing(stair - 2);
    }

    public int climbStairs(int n) {
        return climbing(n);
    }
}


//====================== Top Down Approach (Memoization) ======================

// Time Complexity  : O(n)
// Space Complexity : O(n)

class Solution {

    private int climbing(int stair, int[] DP) {

        if (stair == 0) return 1;
        if (stair < 0) return 0;

        if (DP[stair] != -1) return DP[stair];

        DP[stair] = climbing(stair - 1, DP)
                  + climbing(stair - 2, DP);

        return DP[stair];
    }

    public int climbStairs(int n) {

        int[] DP = new int[n + 1];
        Arrays.fill(DP, -1);

        return climbing(n, DP);
    }
}


//====================== Bottom Up Approach (Tabulation) ======================

// Time Complexity  : O(n)
// Space Complexity : O(n)

class Solution {

    private int climbing(int stair) {

        if (stair == 0) return 0;

        int[] DP = new int[stair + 1];

        DP[0] = 1;
        DP[1] = 1;

        for (int i = 2; i <= stair; i++) {
            DP[i] = DP[i - 1] + DP[i - 2];
        }

        return DP[stair];
    }

    public int climbStairs(int n) {
        return climbing(n);
    }
}


//====================== Space Optimization Approach ======================

// Time Complexity  : O(n)
// Space Complexity : O(1)

class Solution {

    private int climbing(int stair) {

        if (stair == 0) return 0;

        int[] DP = new int[3];

        DP[1] = 1;
        DP[2] = 1;

        while (stair > 1) {

            DP[0] = DP[1];
            DP[1] = DP[2];
            DP[2] = DP[1] + DP[0];

            stair--;
        }

        return DP[2];
    }

    public int climbStairs(int n) {
        return climbing(n);
    }
}
