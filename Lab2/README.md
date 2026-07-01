Here's a README you can use as-is (or tweak) for your `Lab2` submission — just fill in your details where marked:

```markdown
 Lab 2 — Array Algorithms (Interactive Console Applications)

Course:DCIT 204 — Data Structures and Algorithms
Student:** Asley Koryoe Akumah-Odonkor
Student ID:22302400
GitHub:iamasleyyyy

Overview

This lab implements two fundamental array algorithms as interactive Java
console applications. Both programs collect all input from the user using
`java.util.Scanner`, rather than using hardcoded arrays or target values.

 Files

-FindMax.java — Finds the maximum value in a user-entered array and
  the index at which it occurs, using a linear search.
-PairSum.java— Finds a pair of numbers in a user-entered array that
  add up to a user-entered target sum, using a brute-force nested-loop
  search.

How to Run

Compile and run each program separately:

```
java FindMax

```
java FindMax


## Sample Run — Pair Sum


Enter the number of elements in the array: 5
Element [0]: 12
Element [1]: 45
Element [2]: 3
Element [3]: 89
Element [4]: 27

Maximum Value       : 89
Found at Index      : 3
```

## Sample Run: PairSum


Enter the number of elements in the array: 5
```
Element [0]: 2
Element [1]: 7
Element [2]: 11
Element [3]: 15
Element [4]: 4
Enter the Target Sum: 9

PAIR FOUND!
```

Index 1             : 0

Index 2             : 1

Value 1             : 2

Value 2             : 7

Equation            : 2 + 7 = 9
```

## Time Complexity

| Algorithm              | Complexity | Reason |
|-------------------------|------------|--------|
| Find Maximum            | O(n)       | The array is scanned once, comparing each element to the current max. |
| Pair Sum (Brute Force)  | O(n²)      | Two nested loops compare every element against every other element. |


