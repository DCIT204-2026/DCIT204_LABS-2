# Lab 2 — Array Algorithms (Interactive Console Applications)

**Course:** DCIT204 — Data Structures and Algorithms
**Student ID:** 22307393

## Overview
This lab implements two fundamental array algorithms as interactive Java
console applications, taking all input from the user via `Scanner`:

1. **FindMax.java** — Find Maximum Value (Linear Search)
2. **PairSum.java** — Pair Sum (Brute Force / Nested Loop Search)

## Files
```
Lab2/
├── FindMax.java
├── PairSum.java
└── README.md
```

## How to Compile and Run

### FindMax.java
```bash
javac FindMax.java
java FindMax
```

**Sample run:**
```
Enter the number of elements in the array: 5

Enter 5 integer value(s):
  Element [0]: 12
  Element [1]: 45
  Element [2]: 3
  Element [3]: 78
  Element [4]: 21

===== RESULT =====
Array Entered   : [12, 45, 3, 78, 21]
Maximum Value   : 78
Found at Index  : 3
===================
```

### PairSum.java
```bash
javac PairSum.java
java PairSum
```

**Sample run (pair found):**
```
Enter the number of elements in the array: 5

Enter 5 integer value(s):
  Element [0]: 2
  Element [1]: 7
  Element [2]: 11
  Element [3]: 15
  Element [4]: 4

Enter the Target Sum: 9

===== RESULT =====
Pair Found!
Indices : 0 and 1
Values  : 2 and 7
Equation: 2 + 7 = 9
===================
```

**Sample run (no pair found):**
```
Enter the number of elements in the array: 3

Enter 3 integer value(s):
  Element [0]: 1
  Element [1]: 2
  Element [2]: 3

Enter the Target Sum: 100

===== RESULT =====
No pair of numbers in the array sums to 100.
===================
```

## Time Complexity Analysis

| Program   | Algorithm                  | Time Complexity | Space Complexity |
|-----------|-----------------------------|:----------------:|:-----------------:|
| FindMax   | Linear Search               | O(n)             | O(n)              |
| PairSum   | Brute Force (Nested Loop)   | O(n²)            | O(n)              |

- **FindMax** scans the array exactly once, comparing each element to the
  current maximum, giving linear time O(n).
- **PairSum** compares every element against every other element that comes
  after it, giving quadratic time O(n²) in the worst case (no pair exists,
  or the pair is found on the very last comparison). The search stops early
  as soon as a matching pair is found.

## Git Workflow Used
```bash
git clone https://github.com/22307393/DCIT204_LABS-2.git
git checkout -b alberta_22307393
git add .
git commit -m "Completed Lab 2 Array Algorithms"
git push origin alberta_22307393
```