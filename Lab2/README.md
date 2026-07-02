# Lab 2 — Array Algorithms (Find Maximum & Pair Sum)

This lab implements two fundamental array algorithms as interactive
Java console applications. Both programs collect all input from the
user via `java.util.Scanner` — nothing is hardcoded.

## Files

| File          | Description                                                        |
|---------------|---------------------------------------------------------------------|
| `FindMax.java`| Finds the maximum value in an array and the index where it occurs. |
| `PairSum.java`| Brute-force search for a pair of numbers that sum to a target.     |

## Task 1: Find Maximum

**Algorithm:** Linear search.

1. Prompt the user for the array size (must be a positive integer).
2. Prompt the user to enter each element.
3. Scan the array once, tracking the largest value seen and its index.
4. Print the maximum value and its index.

**Time Complexity:** O(n) — one pass through the array.
**Space Complexity:** O(n) — for the array itself.

### Sample Run

```
Enter the number of elements in the array: 5
Enter 5 integer value(s):
  Element [0]: 12
  Element [1]: 45
  Element [2]: 3
  Element [3]: 45
  Element [4]: 8

================ RESULTS ================
Array Entered   : [12, 45, 3, 45, 8]
Maximum Value   : 45
Found at Index  : 1
===========================================
```

*(Note: when duplicate maximums exist, the first occurrence is reported.)*

## Task 2: Pair Sum (Brute Force)

**Algorithm:** Nested loop (brute force) search — for every index `i`,
check every index `j > i` to see if `numbers[i] + numbers[j]` equals
the target. The search stops at the first matching pair found.

1. Prompt the user for the array size.
2. Prompt the user to enter each element.
3. Prompt the user for a target sum.
4. Search all index pairs `(i, j)` with `i < j`.
5. Report the indices, values, and equation if a pair is found;
   otherwise report that no pair exists.

**Time Complexity:** O(n²) — nested loops compare every pair.
**Space Complexity:** O(n) — for the array itself.

### Sample Run (pair found)

```
Enter the number of elements in the array: 4
Enter 4 integer value(s):
  Element [0]: 2
  Element [1]: 7
  Element [2]: 11
  Element [3]: 15
Enter the Target Sum: 9

================ RESULTS ================
Array Entered : [2, 7, 11, 15]
Target Sum    : 9
Pair Found!
  Index 1 : 0 -> Value: 2
  Index 2 : 1 -> Value: 7
  Equation: 2 + 7 = 9
===========================================
```

### Sample Run (no pair found)

```
Enter the number of elements in the array: 3
Enter 3 integer value(s):
  Element [0]: 1
  Element [1]: 2
  Element [2]: 3
Enter the Target Sum: 100

================ RESULTS ================
Array Entered : [1, 2, 3]
Target Sum    : 100
No pair was found whose sum equals 100.
===========================================
```

## How to Compile and Run

```bash
javac FindMax.java
java FindMax

javac PairSum.java
java PairSum
```

## Learning Outcomes Covered

- Reading user input safely with `Scanner`
- Working with 1D arrays
- Linear search (Find Maximum)
- Brute-force nested-loop search (Pair Sum)
- Basic time/space complexity analysis
- Clean, readable, well-commented Java code
