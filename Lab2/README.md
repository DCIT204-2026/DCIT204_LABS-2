# DCIT 204 – Lab 2: Interactive Array Algorithms

This lab implements two fundamental array algorithms as interactive
console applications using Java's `Scanner` class for user input.

## Files

| File | Description |
|------|-------------|
| `FindMax.java` | Finds the maximum value in a user-supplied array and its index. |
| `PairSum.java` | Uses brute-force (nested loop) search to find a pair of elements that sum to a user-supplied target. |

## 1. FindMax.java

**Algorithm:** Linear Scan
**Time Complexity:** O(n)

### How it works
1. Prompts the user for the number of elements, `n`.
2. Reads `n` integers into an array.
3. Scans the array once, keeping track of the largest value seen so far
   and the index at which it occurs.
4. Prints the array, the maximum value, and its index.

### Sample Run
```
Enter the number of elements in the array: 5
Enter 5 integer elements:
Element [0]: 12
Element [1]: 45
Element [2]: 3
Element [3]: 78
Element [4]: 22

----- RESULTS -----
Array: [12, 45, 3, 78, 22]
Maximum Value : 78
Found at Index: 3
--------------------
```

### Compile & Run
```
javac FindMax.java
java FindMax
```

## 2. PairSum.java

**Algorithm:** Brute Force (Nested Loop) Search
**Time Complexity:** O(n^2)

### How it works
1. Prompts the user for the number of elements, `n`.
2. Reads `n` integers into an array.
3. Prompts the user for a target sum.
4. Uses two nested loops (`i` from `0` to `n-1`, `j` from `i+1` to `n-1`)
   to check every unique pair of elements for a sum equal to the target.
5. If a matching pair is found, prints both indices, both values, and
   the equation, then stops searching.
6. If no pair sums to the target, prints a message stating so.

### Sample Run (pair found)
```
Enter the number of elements in the array: 5
Enter 5 integer elements:
Element [0]: 2
Element [1]: 7
Element [2]: 11
Element [3]: 15
Element [4]: 4
Enter the Target Sum: 9

----- RESULTS -----
Pair Found!
Index 1: 0  -> Value: 2
Index 2: 1  -> Value: 7
Equation: 2 + 7 = 9
--------------------
```

### Sample Run (no pair found)
```
Enter the number of elements in the array: 3
Enter 3 integer elements:
Element [0]: 1
Element [1]: 2
Element [2]: 3
Enter the Target Sum: 100

No pair of elements in the array sums to 100.
```

### Compile & Run
```
javac PairSum.java
java PairSum
```

## Concepts Reinforced
- User input handling with `Scanner`
- Array declaration, population, and traversal
- Loops (single and nested)
- Brute-force searching strategy
- Time complexity analysis (O(n) vs O(n^2))
- Clean, readable, well-commented Java code
