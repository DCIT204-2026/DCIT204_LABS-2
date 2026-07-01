# Lab 2: Interactive Array Algorithms

**Student:** Oluwanifemi Salami
**Student ID:** 22260038
**Course:** DCIT 204

## Overview
This lab implements two interactive array algorithms using Java's Scanner class for user input:

1. **FindMax.java** — finds the maximum value in an array and its index.
2. **PairSum.java** — finds a pair of numbers in an array whose sum equals a target value, using brute-force nested loops.

## How to Run

Compile:
javac FindMax.java
javac PairSum.java

Run:
java FindMax
java PairSum

## Time Complexity

**FindMax**
- Single pass through the array: O(n)
- Space complexity: O(1) extra space (excluding the input array)

**PairSum (Brute Force)**
- Nested loop checks every pair once: O(n²)
- Space complexity: O(1) extra space (excluding the input array)
- A faster O(n) solution exists using a HashMap, but this lab specifically requires the brute-force approach.

## Sample Runs

**FindMax**
Enter the number of elements in the array: 5
Element [0]: 3
Element [1]: 9
Element [2]: 1
Element [3]: 7
Element [4]: 4
===== RESULTS =====
Array: [3, 9, 1, 7, 4]
Maximum Value: 9
Found at Index: 1

**PairSum**
Enter the number of elements in the array: 4
Element [0]: 2
Element [1]: 7
Element [2]: 11
Element [3]: 15
Enter the Target Sum: 9
===== PAIR FOUND =====
Index 0 and Index 1
Values: 2 and 7
Equation: 2 + 7 = 9