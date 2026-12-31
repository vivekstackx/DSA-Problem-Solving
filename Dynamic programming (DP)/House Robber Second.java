
class Solution {

    // 1. Recursion (Brute Force)
    // Time Complexity: O(2^n)
    // Space Complexity: O(n)

    private int maxMoney(int house, int[] arr, boolean flag) {

        if (flag) {
            if (house == 1) return arr[1];
            if (house == 0) return 0;
        } else {
            if (house == 0) return arr[0];
            if (house < 0) return 0;
        }

        return Math.max(
            arr[house] + maxMoney(house - 2, arr, flag),
            maxMoney(house - 1, arr, flag)
        );
    }

    public int rob(int[] nums) {

        int n = nums.length;

        if (n == 0) return 0;
        if (n == 1) return nums[0];

        return Math.max(
            maxMoney(n - 2, nums, false),
            maxMoney(n - 1, nums, true)
        );
    }
}


// 2. Top-Down (Memoization)
// Time Complexity: O(n)
// Space Complexity: O(n)

class Solution {

    private int maxMoney(int house, int[] arr, boolean flag, int[] DP) {

        if (flag) {
            if (house == 1) return arr[1];
            if (house == 0) return 0;
        } else {
            if (house == 0) return arr[0];
            if (house < 0) return 0;
        }

        if (DP[house] != -1) return DP[house];

        DP[house] = Math.max(
            arr[house] + maxMoney(house - 2, arr, flag, DP),
            maxMoney(house - 1, arr, flag, DP)
        );

        return DP[house];
    }

    public int rob(int[] nums) {

        int n = nums.length;

        if (n == 0) return 0;
        if (n == 1) return nums[0];

        int[] DP = new int[n];
        Arrays.fill(DP, -1);

        int a = maxMoney(n - 2, nums, false, DP);

        Arrays.fill(DP, -1);

        int b = maxMoney(n - 1, nums, true, DP);

        return Math.max(a, b);
    }
}


// 3. Bottom-Up (Tabulation)
// Time Complexity: O(n)
// Space Complexity: O(n)

class Solution {

    private int maxMoney(int[] arr) {

        int n = arr.length;

        if (n == 0) return 0;
        if (n == 1) return arr[0];

        int[] DP = new int[n];

        // First house excluded
        DP[0] = 0;
        DP[1] = arr[1];

        for (int i = 2; i < n; i++) {
            DP[i] = Math.max(
                DP[i - 2] + arr[i],
                DP[i - 1]
            );
        }

        int first = DP[n - 1];

        // Last house excluded
        DP[0] = arr[0];
        DP[1] = Math.max(arr[0], arr[1]);

        for (int i = 2; i < n - 1; i++) {
            DP[i] = Math.max(
                DP[i - 2] + arr[i],
                DP[i - 1]
            );
        }

        return Math.max(first, DP[n - 2]);
    }

    public int rob(int[] nums) {
        return maxMoney(nums);
    }
}


// 4. Space Optimization
// Time Complexity: O(n)
// Space Complexity: O(1)

class Solution {

    private int maxMoney(int[] arr) {

        int n = arr.length;

        if (n == 0) return 0;
        if (n == 1) return arr[0];

        int[] DP = new int[3];

        // First house excluded
        DP[1] = 0;
        DP[2] = arr[1];

        for (int i = 2; i < n; i++) {

            DP[0] = DP[1];
            DP[1] = DP[2];

            DP[2] = Math.max(
                DP[0] + arr[i],
                DP[1]
            );
        }

        int first = DP[2];

        // Last house excluded
        DP[1] = arr[0];
        DP[2] = Math.max(arr[0], arr[1]);

        for (int i = 2; i < n - 1; i++) {

            DP[0] = DP[1];
            DP[1] = DP[2];

            DP[2] = Math.max(
                DP[0] + arr[i],
                DP[1]
            );
        }

        return Math.max(first, DP[2]);
    }

    public int rob(int[] nums) {
        return maxMoney(nums);
    }
}
