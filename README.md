# DCIT 204 - Lab 2: Interactive Array Algorithms

## Time Complexity Analysis

### 1. Find Maximum Value (`FindMax.java`)
* **Time Complexity:** $O(n)$ where $n$ is the number of elements in the array.
* **Reasoning:** The algorithm iterates through the array exactly once using a single sequential loop to evaluate individual array items against the current baseline maximum value.

### 2. Pair Sum Brute Force (`PairSum.java`)
* **Time Complexity:** $O(n^2)$ where $n$ is the total elements in the array.
* **Reasoning:** The implementation uses nested loops. For an array of size $n$, the outer loop runs up to $n$ times, and the inner loop scans the remaining elements to test pairs, matching the classic $\frac{n(n-1)}{2}$ comparison pattern.