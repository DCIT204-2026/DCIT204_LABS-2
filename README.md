# DCIT 204 – Lab 2: Interactive Array Algorithms

## Overview
This lab implements two fundamental array algorithms as interactive
console applications using Java's `Scanner` class for user input.

## Files

### FindMax.java
Finds the maximum value in a user-supplied array and reports the
index at which it occurs.

How it works:
1. Prompts the user for the array size `n`.
2. Reads `n` integers into an array.
3. Performs a single linear scan (O(n)) comparing each element to a
   running maximum, updating the max value and its index whenever a
   larger element is found.
4. Prints the array, the maximum value, and its index.

**Time Complexity:** O(n) — one pass through the array.

### PairSum.java
Searches for a pair of elements in a user-supplied array whose sum
equals a target value, using a brute-force nested-loop search.

How it works:
1. Prompts the user for the array size `n`.
2. Reads `n` integers into an array.
3. Prompts the user for a target sum.
4. Uses two nested loops: for each index `i`, checks every index
   `j > i` to see if `arr[i] + arr[j] == target`.
5. Stops at the first matching pair found and prints both indices,
   both values, and the equation. If no pair sums to the target, it
   prints a message saying so.

**Time Complexity:** O(n²) — nested loop brute-force search.

## How to Compile and Run

```bash
javac FindMax.java
java FindMax

javac PairSum.java
java PairSum
```

## Sample Run — FindMax

```
Enter the number of elements in the array: 5
Enter 5 integer values:
Element [0]: 10
Element [1]: 3
Element [2]: 45
Element [3]: 22
Element [4]: 7

===== Find Maximum Results =====
Array: [10, 3, 45, 22, 7]
Maximum Value : 45
Found at Index: 2
=================================
```

## Sample Run — PairSum

```
Enter the number of elements in the array: 5
Enter 5 integer values:
Element [0]: 10
Element [1]: 3
Element [2]: 45
Element [3]: 22
Element [4]: 7
Enter the Target Sum: 25

===== Pair Sum Results =====
Pair Found!
Index 1: 1 -> Value: 3
Index 2: 3 -> Value: 22
Equation: 3 + 22 = 25
=============================
```
