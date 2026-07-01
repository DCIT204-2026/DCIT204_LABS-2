# DCIT 204 Lab 2: Interactive Array Algorithms

This project contains two Java console programs that work with arrays.

## Files

* `FindMax.java`: Finds the maximum value in an array and displays its index.
* `PairSum.java`: Finds two numbers in an array whose sum is equal to a target value.

## FindMax.java

This program asks the user to enter the size of an array and then enter the elements of the array. It then searches through the array to find the maximum value and its index.

### Time Complexity

The time complexity is **O(n)** because the program goes through the array once to find the maximum value.

## PairSum.java

This program asks the user to enter the size of an array, the elements of the array, and a target sum. It then uses a brute force method with nested loops to check whether any two numbers in the array add up to the target sum.

### Time Complexity

The time complexity is **O(n²)** because the program uses nested loops to compare each element with the other elements.

## How to Compile

```bash
javac FindMax.java
javac PairSum.java
```

## How to Run

```bash
java FindMax
java PairSum
```

## Example

For `FindMax.java`, if the array is:

```text
2 9 4 12 7
```

The maximum value is:

```text
12
```

The index is:

```text
3
```

For `PairSum.java`, if the array is:

```text
2 4 6 8 10
```

and the target sum is:

```text
14
```

One valid pair is:

```text
4 + 10 = 14
```
