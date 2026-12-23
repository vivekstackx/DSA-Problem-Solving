// DP :) Recursive -> Top Down -> Bottom Up -> Space Optimization

//====================== Recursive Approach ( Brute Force Recursion ) ===========================

// Time Complexity: O(2^n)
// Space Complexity: O(n) - Recursion Stack

class Solution {

    private int climbing(int stair, int n) {

        if (n == 0) return 0;
        if (stair == n) return 1;
        if (stair > n) return 0;

        return climbing(stair + 1, n) + climbing(stair + 2, n);
    }

    public int climbStairs(int n) {

        return climbing(0, n);
    }
}


// DP Applying on Recursion Code

//====================== Top Down Approach ( Memoization ) ===========================

// Time Complexity: O(n)
// Space Complexity: O(n) - DP Array + Recursion Stack

class Solution {

    // Top Down Approach
    private int climbing(int stair, int n, int[] DP) {

        // Step 1: Base Case
        if (n == 0) return 0;
        if (stair == n) return 1;
        if (stair > n) return 0;

        // Step 2: Memoization Check
        // Agar answer pehle calculate ho chuka hai, toh directly DP se return karo.
        if (DP[stair] != -1) return DP[stair];

        // Step 3: Store the Answer
        DP[stair] = climbing(stair + 1, n, DP) + climbing(stair + 2, n, DP);

        return DP[stair];
    }

    public int climbStairs(int n) {

        int[] DP = new int[n];
        Arrays.fill(DP, -1);

        return climbing(0, n, DP);
    }
}


//====================== Bottom Up Approach ( Tabulation ) ===========================

// Time Complexity: O(n)
// Space Complexity: O(n) - DP Array

class Solution {

    // Bottom Up Approach
    private int climbing(int stair) {

        if (stair == 0) return 0;

        int[] DP = new int[stair + 1];

        // Base Cases
        DP[stair] = 1;
        DP[stair - 1] = 1;

        // Calculate answers from the last stair to the first stair.
        for (int i = stair - 2; i >= 0; i--) {
            DP[i] = DP[i + 1] + DP[i + 2];
        }

        return DP[0];
    }

    public int climbStairs(int n) {

        return climbing(n);
    }
}


//====================== Space Optimization Approach ===========================

// Time Complexity: O(n)
// Space Complexity: O(1) - Fixed-size DP Array

class Solution {

    private int climbing(int stair) {

        if (stair == 0) return 0;

        int[] DP = new int[3];

        // Base Cases
        DP[0] = 1;
        DP[1] = 1;

        while (stair > 1) {

            // Shifting
            DP[2] = DP[1];
            DP[1] = DP[0];
            DP[0] = DP[1] + DP[2];

            stair--;
        }

        return DP[0];
    }

    public int climbStairs(int n) {

        return climbing(n);
    }
}
