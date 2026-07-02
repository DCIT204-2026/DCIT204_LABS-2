# DCIT 204 - Lab 2: Interactive Array Algorithms

## Assignment Information



FindMax.java implementation



&#x20;   FIND MAXIMUM VALUE IN ARRAY

Enter the number of elements in the array: 5



Enter 5 integer values:

Element \[0]: 23

Element \[1]: 45

Element \[2]: 12

Element \[3]: 67

Element \[4]: 34



&#x20;   RESULTS

Array Elements: 23, 45, 12, 67, 34



Maximum Value: 67

Index of Maximum Value: 3





PairSum Implementation



&#x20;   PAIR SUM BRUTE FORCE SEARCH



Enter the number of elements in the array: 5



Enter 5 integer values:

Element \[0]: 2

Element \[1]: 7

Element \[2]: 4

Element \[3]: 9

Element \[4]: 3



Enter the Target Sum: 11



Array Elements: 2, 7, 4, 9, 3

Target Sum: 11



&#x20;   SEARCH RESULTS



✓ PAIR FOUND!

&#x20; Index 0 + Index 3

&#x20; 2 + 9 = 11



Search completed. Found 1 unique pair(s).

Time Complexity: O(n²) - Brute Force Algorithm

Number of comparisons: 10 (n(n-1)/2)



## 

## Time Complexity Analysis

|Algorithm|Time Complexity|Space Complexity|
|-|-|-|
|Find Maximum|O(n)|O(1)|
|Pair Sum|O(n²)|O(1)|

**Pair Sum Complexity:**

* Number of comparisons: n(n-1)/2
* Best case: First pair found quickly
* Worst case: No pairs found, checks all combinations

## 

