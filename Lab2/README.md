# Lab 2: Interactive Array Algorithms

**Course:** DCIT204 – Data Structures and Algorithms
**Student:** Samuel Dadzie (22298847)

## Overview
This lab implements two interactive console programs in Java that take all
input from the user via `Scanner`, instead of using hardcoded arrays.

## Files

### 1. `FindMax.java`
Finds the maximum value in a user-supplied array and the index at which it occurs.

**Algorithm:**
- Assume the first element is the max.
- Loop through the rest of the array once, updating the max value and its
  index whenever a larger element is found.

**Time Complexity:** O(n) — single pass through the array.
**Space Complexity:** O(n) — for storing the input array.

### 2. `PairSum.java`
Searches for a unique pair of elements in a user-supplied array whose sum
equals a target value, using brute force.

**Algorithm:**
- Use two nested loops: the outer loop fixes index `i`, the inner loop
  checks every index `j > i`.
- If `arr[i] + arr[j] == target`, report the pair and stop searching.
- If no pair is found after checking all combinations, report that.

**Time Complexity:** O(n²) — every element is compared against every
element after it (~n(n-1)/2 comparisons in the worst case).
**Space Complexity:** O(n) — for storing the input array.

## How to Run

```bash
# Compile
javac FindMax.java
javac PairSum.java

# Run
java FindMax
java PairSum
```

## Sample Run — FindMax
```
Enter the number of elements in the array: 5
Enter 5 array elements:
Element [0]: 4
Element [1]: 1
Element [2]: 9
Element [3]: 2
Element [4]: 7

==RESULT ==
Array Entered : [4, 1, 9, 2, 7]
Maximum Value : 9
Found at Index: 2
==
```

## Sample Run — PairSum
```
Enter the number of elements in the array: 5
Enter 5 array elements:
Element [0]: 2
Element [1]: 7
Element [2]: 11
Element [3]: 15
Element [4]: 3
Enter the Target Sum: 9

=== PAIR FOUND ===
Indices : 0 and 1
Values  : 2 and 7
Equation: 2 + 7 = 9
===
```
