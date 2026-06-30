# Lab 2 – Interactive Array Algorithms

## Files
- `FindMax.java` — Finds the maximum value in a user-entered array and its index.
- `PairSum.java` — Searches for a unique pair of numbers in a user-entered array whose sum equals a user-given target, using a brute-force nested loop.

## How to Run

Compile and run each program separately:

```bash
javac FindMax.java
java FindMax
```

```bash
javac PairSum.java
java PairSum
```

## FindMax.java
- Prompts the user for the array size and each element.
- Performs a linear search (O(n)) through the array to find the maximum value and its index.
- Displays the array, the maximum value, and the index where it occurs.

## PairSum.java
- Prompts the user for the array size, each element, and a target sum.
- Uses brute-force search (nested loops, O(n²)) to check every pair of elements.
- If a pair is found whose sum equals the target, displays both indices, both values, and the equation.
- If no pair is found, prints a message indicating no pair exists.
