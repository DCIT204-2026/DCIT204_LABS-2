# DCIT 204 – Lab 2: Interactive Array Algorithms

**Student:** Caleb Baffoe
**Student ID:** 22392653  
**Branch:** `caleb_22392653`

---

## Overview

This lab implements two fundamental array algorithms as interactive console applications using Java's `Scanner` class for all user input.

---

## Task 1 — Find Maximum (`FindMax.java`)

Finds the **largest value** in a user-supplied array and reports its value and index.

**Algorithm:** Linear scan (single pass)  
**Time Complexity:** O(n)

**Sample Run:**
```
Enter the number of elements: 5
  Element [0]: 3
  Element [1]: 9
  Element [2]: 1
  Element [3]: 7
  Element [4]: 5

  Maximum Value : 9
  Found at Index: 1
```

---

## Task 2 — Pair Sum Brute Force (`PairSum.java`)

Searches for all pairs of elements whose sum equals a user-specified target value.

**Algorithm:** Brute-force nested loop  
**Time Complexity:** O(n²)

**Sample Run:**
```
Enter the number of elements: 5
  Element [0]: 2
  Element [1]: 7
  Element [2]: 4
  Element [3]: 3
  Element [4]: 6
Enter the Target Sum: 9

  Pair(s) Found:
    Index [0] and Index [1]  →  2 + 7 = 9
    Index [2] and Index [4]  →  4 + ... (depends on input)
```

---

## Project Structure

```
Lab2/
├── FindMax.java   – Task 1: Find Maximum Value
├── PairSum.java   – Task 2: Pair Sum (Brute Force)
└── README.md      – This file
```

---

## How to Compile & Run

```bash
# Compile
javac FindMax.java
javac PairSum.java

# Run
java FindMax
java PairSum
```
