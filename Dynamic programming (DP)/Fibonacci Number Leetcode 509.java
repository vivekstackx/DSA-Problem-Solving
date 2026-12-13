// DP :)  Recurssive -> Top Down -> Bottom Up -> Space Optimization

//====================== Recurssive Approach ( Brute Force Recursion ) ===========================
class Solution {
    
    public int fib(int n) {
        
        if(n <= 1) return n;

        return fib(n - 1) + fib(n - 2);
    }
}
// DP Applying on Recursion Code
//====================== Top Down Approach ( Memoization ) ===========================
class Solution {
    
    // Top Down Approach
    private int fibonacciOf(int n, int[] DP){

      // Step 1: Base Case
         if(n <= 1) return n;

      // Step 2: Memoization Check ( Agar kisi subproblem ka answer pehle calculate ho chuka hai, toh dobara recursion chalane ki zaroorat nahi. )
         if(DP[n] != -1) return DP[n];

      // Step 3: Store the Answer ( Dono smaller subproblems ke answers calculate karke DP array mein store kar rahe ho. )
         DP[n] = fibonacciOf(n - 1 , DP) + fibonacciOf(n - 2, DP);

         return DP[n];
    }

    public int fib(int n) {
        
        int[] DP = new int[n + 1];

        Arrays.fill(DP , -1);

        return fibonacciOf(n, DP);
    }
}

//====================== Bottom Up Approach (Tabulation ) ===========================
class Solution {
    
    // Bottom Up Approach
    private int fibonacciOf(int n, int[] DP){
       
       if(n == 0) return 0;
       
       // base case
       DP[0] = 0;
       DP[1] = 1;

       for(int i = 2; i <= n; i++){
          
          DP[i] = DP[i - 1] + DP[i - 2];
       }

       return DP[n];
        
    }

    public int fib(int n) {
        
        int[] DP = new int[n + 1];

        return fibonacciOf(n, DP);
    }
}

//====================== Space Optimization Approach ===========================
class Solution {
    
    // Space Optimization Approach
    private int fibonacciOf(int n, int[] DP){
     
      DP[0] = 0;
      DP[1] = 1;
      DP[2] = 1;

      for(int i = 3; i <= n; i++){
        
        // shifting
         DP[0] = DP[1];
         DP[1] = DP[2];
         DP[2] = DP[0] + DP[1];

      }
      
      return DP[2];
    }

    public int fib(int n) {
        
        if(n == 0) return 0;

        int[] DP = new int[3];

        return fibonacciOf(n, DP);
    }
}
