// =======================  # Dynamic Programming (DP) – Notes ==============================================

## Day 1: Introduction to DP (Fibonacci)

### 1. What is Dynamic Programming?

Dynamic Programming (DP) is a problem-solving technique used to avoid repeated calculations by storing the results of previously solved subproblems.

**Main idea:** Calculate a result once and reuse it whenever needed.

### 2. Four Stages of Solving a DP Problem

Try to understand a DP problem through these four stages:

#### 1. Recursion (Brute Force)
- Solve the problem by breaking it into smaller subproblems.
- The same subproblems may be calculated multiple times.
- It is usually the starting point for understanding a DP problem.

**Fibonacci:** `fib(n) = fib(n-1) + fib(n-2)`

- Time Complexity: `O(2ⁿ)`
- Space Complexity: `O(n)` – recursion stack.

#### 2. Top-Down (Memoization)
- Start with the recursive approach.
- Store the results of already solved subproblems.
- If a result is already available, reuse it instead of calculating it again.

**Key Idea:** Recursion + Storage = Memoization

- Time Complexity: `O(n)`
- Space Complexity: `O(n)` – DP array + recursion stack.

#### 3. Bottom-Up (Tabulation)
- Solve smaller subproblems first.
- Store their results in a DP array.
- Use those results to calculate bigger subproblems.
- Usually uses loops instead of recursion.

**Key Idea:** Start from base cases and build towards the final answer.

- Time Complexity: `O(n)`
- Space Complexity: `O(n)` – DP array.

#### 4. Space Optimization
- Sometimes, we don't need to store every previous result.
- We only keep the values required to calculate the next result.
- This helps reduce extra memory usage.

**Fibonacci:** Only the previous two values are needed.

- Time Complexity: `O(n)`
- Space Complexity: `O(1)` – constant extra space.

---

### 3. Important Concepts

**Memoization**
- A technique used in Top-Down DP.
- Stores previously calculated results.
- Helps avoid repeated calculations.

**Tabulation**
- A technique used in Bottom-Up DP.
- Solves smaller subproblems first.
- Builds the final answer iteratively.

**Difference:**
- Memoization generally uses recursion.
- Tabulation generally uses iteration (loops).

### 4. My Learning Approach

Whenever I solve a DP problem, I will try to follow these four stages:

1. Recursion (Brute Force)
2. Top-Down (Memoization)
3. Bottom-Up (Tabulation)
4. Space Optimization

**Remember:** First understand the logic, then optimize the solution.
//===================================================================================
