# Lab 2 - Interactive Array Algorithms

This lab implements two fundamental arrays in java, both built to collect input interactively from the user via the `Scanner`
class.

## Files
- `FindMax.java` - Finds the maximum value in an array and its index.
- `PairSum.java` - Searches for a pair of numbers in an array whose sum equals a target value, using a brute-force nested-loop approach.

## How to Run

Each program is self-contained and runs independently.

### FindMax.java
1. Compile and run the file.
2. Enter the number of elements when prompted.
3. Enter each array element one at a time.
4. The program prints the maximum value and the index at which it occurs.

### PairSum.java
1. Compile and run the file.
2. Enter the number of elements when prompted.
3. Enter each array element one at a time.
4. Enter a target sum
5. The program searches all pairs and prints the first matching pair's indices, values and equation. If no pair sums to the target, it prints a message stating so.


## Algorithm Details & Time Complexity
**Find Maximum (Linear Search)**
The array is scanned once, tracking the largest value and its index as it goes.
- Time Complexity: **O(n)** - a single pass through the array.

**Pair Sum (Brute Force)**
Every possible pair `(i,j)` with `j > i` is checked using nested loops, so no pair is checked twice and no element is paired with itself.
- Time Complexity: **O(n^2)** - for each element, the rest of the array is scanned for a matching partner.

## Author
Michelle (Student ID: 22302392)