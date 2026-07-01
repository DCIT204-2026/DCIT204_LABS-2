# DCIT 204 – Lab 2: Interactive Array Algorithms

## FindMax.java

**Approach:** Linear Search

The program collects the array size and elements from the user via `Scanner`, then performs a single pass through the array to track the largest value seen so far and the index at which it occurs.

**How it works:**
1. Prompt for array size (validated to be greater than 0).
2. Prompt for each element and store it in the array.
3. Initialize `maxValue` and `maxIndex` using the first element.
4. Loop from index `1` to the end of the array, updating `maxValue`/`maxIndex` whenever a larger value is found.
5. Print the original array, the maximum value, and its index in a formatted results block.

**Time Complexity:** `O(n)` — the array is traversed exactly once, since only a single comparison is needed per element.

**Space Complexity:** `O(n)` — for storing the input array (`O(1)` additional space beyond the array itself).

---

## PairSum.java

**Approach:** Brute Force (Nested Loop) Search

The program collects the array size, elements, and a target sum from the user, then checks every possible pair of elements to see if any two values add up to the target.

**How it works:**
1. Prompt for array size (validated to be greater than 0).
2. Prompt for each element and store it in the array.
3. Prompt for the target sum.
4. Use two nested loops: the outer loop fixes an index `i`, and the inner loop checks every index `j > i`, testing whether `numbers[i] + numbers[j] == target`.
5. As soon as a match is found, print both indices, their values, and the equation, then stop searching (using a `pairFound` flag to break out of both loops).
6. If no pair sums to the target after checking all combinations, print a "no pair found" message.

**Time Complexity:** `O(n²)` — every unique pair `(i, j)` is checked in the worst case, since the brute-force approach does not skip any combinations.

**Space Complexity:** `O(n)` — for storing the input array (`O(1)` additional space for tracking indices/flags).
