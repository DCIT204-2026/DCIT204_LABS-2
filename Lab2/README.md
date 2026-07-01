# DCIT 204 – Lab 2: Interactive Array Algorithms

**Name:** Kej
**Student ID:** 22262429

## Overview
This lab implements two interactive array algorithms in Java using `Scanner`
for all input: no hardcoded data.

## Files
- `FindMax.java` — finds the maximum value in a user-supplied array and its index.
- `PairSum.java` — brute-force search for a pair of elements summing to a user-supplied target.

## Task 1: Find Maximum
1. Prompts for array size, then reads that many integers.
2. Iterates through the array once, tracking the running maximum value and its index.
3. Prints the maximum value and the index at which it occurs.

**Time Complexity:** O(n) — single pass through the array.

## Task 2: Pair Sum (Brute Force)
1. Prompts for array size, reads the elements, then reads a target sum.
2. Uses a nested loop to check every unique pair `(i, j)` where `i < j`.
3. If `array[i] + array[j] == target`, prints both indices, both values, and the equation.
4. If no such pair exists, prints a message stating so.

**Time Complexity:** O(n²) — nested loop checks every pair combination.

## How to Run

```bash
javac FindMax.java
java FindMax

javac PairSum.java
java PairSum
```

## Sample Run — FindMax
```
Enter the number of elements in the array: 4
Enter 4 integers:
Element 0: 3
Element 1: 9
Element 2: 1
Element 3: 7

--- Result ---
Maximum Value: 9
Found at Index: 1
```

## Sample Run — PairSum
```
Enter the number of elements in the array: 4
Enter 4 integers:
Element 0: 2
Element 1: 4
Element 2: 6
Element 3: 8
Enter the Target Sum: 10

--- Result ---
Pair Found at Indices: 1 and 2
Values: 4 and 6
Equation: 4 + 6 = 10
```
