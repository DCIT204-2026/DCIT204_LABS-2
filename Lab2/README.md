DCIT 204 – Lab 2: Interactive Array Algorithms
Overview

Two interactive Java console programs that use Scanner to collect array input from the user.
FindMax.java – Finds the maximum value in an array and its index.

PairSum.java – Finds a pair of numbers that add up to a target sum using brute force.
How to Run
Find Maximum

javac FindMax.java

java FindMax
Pair Sum

javac PairSum.java

java PairSum
Algorithm Notes
Find Maximum (Linear Search)

Loops through the array once, tracking the largest value and its index.
Time Complexity: O(n)

Pair Sum (Brute Force)

Uses two nested loops to check every possible pair of numbers against the target sum.
Time Complexity: O(n²)