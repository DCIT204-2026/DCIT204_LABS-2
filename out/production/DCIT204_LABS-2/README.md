# DCIT 204 – Lab 2: Interactive Array Algorithms

## Overview
This lab implements two interactive console programs in Java that accept user input via `Scanner` and apply fundamental array algorithms.

---

## Programs

### Task 1 – FindMax.java
Finds the **maximum value** in a user-supplied integer array and reports its index.

**Algorithm:** Linear search
**Time Complexity:** O(n)

**Sample Run:**
```
Enter the number of elements the array should be: 4
For the  4 integer(s), enter one at a time:
  Element at [0]: 67
  Element at [1]: 34
  Element at [2]: 756
  Element at [3]: 656

 Results: 
The maximum Value in the array is : 756
The value was found at Index: 2
```

---

### Task 2 – PairSum.java
Searches for a **unique pair of elements** whose sum equals a user-provided target, using a brute-force nested loop.

**Algorithm:** Brute-force nested loop  
**Time Complexity:** O(n²)

**Sample Run (pair found):**
```
Enter the number of elements: 5
Enter 5 integer(s) one at a time:
  Element [0]: 2
  Element [1]: 7
  Element [2]: 11
  Element [3]: 15
  Element [4]: 4

Enter the Target Sum: 9

========== RESULTS ==========
Pair found!
Index [0] = 2
Index [1] = 7
Equation: 2 + 7 = 9
==============================
```

**Sample Run (no pair found):**
```
Enter the number of elements in the array: 3
For the 3 integer(s), enter one at a time:
  Element at [0]: 12
  Element at [1]: 12
  Element at [2]: 12

Enter the Target Sum: 36

 RESULTS:
No pair found that adds up to 36.
```

---

## How to Compile and Run

```bash
# Compile
javac FindMax.java
javac PairSum.java

# Run
java FindMax
java PairSum
```

---

## Project Structure
```
Lab2/
├── FindMax.java
├── PairSum.java
└── README.md
```
