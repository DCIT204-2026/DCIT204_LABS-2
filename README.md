# DCIT 204 – Lab 2: Interactive Array Algorithms

## Overview
This project implements two interactive console programs in Java that
demonstrate fundamental array algorithms using user input via `Scanner`.

## Files
- **FindMax.java** — Finds the maximum value in an array and its index using linear search.
- **PairSum.java** — Finds a pair of array elements that sum to a target value using brute-force nested-loop search.

## How to Compile and Run

### Find Maximum
```bash
javac FindMax.java
java FindMax
```
Example run:
```
Enter the number of elements in the array: 5
Enter 5 integer value(s):
  Element [0]: 3
  Element [1]: 8
  Element [2]: 1
  Element [3]: 9
  Element [4]: 4

=========================================
                RESULTS
=========================================
Array Entered      : [3, 8, 1, 9, 4]
Maximum Value       : 9
Index of Maximum    : 3
=========================================
```

### Pair Sum
```bash
javac PairSum.java
java PairSum
```
Example run:
```
Enter the number of elements in the array: 4
Enter 4 integer value(s):
  Element [0]: 2
  Element [1]: 7
  Element [2]: 11
  Element [3]: 15

Enter the Target Sum: 9

=========================================
                RESULTS
=========================================
Pair Found!
Index 1        : 0  (Value: 2)
Index 2        : 1  (Value: 7)
Equation       : 2 + 7 = 9
=========================================
```

## Algorithm Analysis

| Program  | Algorithm            | Time Complexity | Space Complexity |
|----------|-----------------------|------------------|-------------------|
| FindMax  | Linear Search          | O(n)             | O(1)              |
| PairSum  | Brute Force (Nested Loop) | O(n²)         | O(1)              |

**FindMax** makes a single pass through the array, comparing each element
to the current maximum — this gives it linear time complexity.

**PairSum** uses two nested loops to check every possible pair of elements
against the target sum, giving it quadratic time complexity. (A faster
O(n) solution using a hash set exists, but this lab specifically asks for
the brute-force approach to build intuition before optimizing.)

## Author
_(Add your name and student ID here before submitting)_
