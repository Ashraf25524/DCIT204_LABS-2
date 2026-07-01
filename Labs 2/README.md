# CIT 204 – Lab 2: Interactive Array Algorithms

## Overview
This project contains two interactive Java console applications that
demonstrate fundamental array algorithms using user input collected via
the `Scanner` class.

| File | Description |
|------|--------------|
| `FindMax.java` | Finds the maximum value in a user-supplied array and reports its index. |
| `PairSum.java` | Uses a brute-force nested-loop search to find a pair of numbers in a user-supplied array whose sum equals a target value. |

## Requirements
- Java Development Kit (JDK) 8 or later
- A terminal / command prompt

## How to Compile and Run

### 1. Find Maximum
```bash
javac FindMax.java
java FindMax
```
**Sample interaction:**
```
Enter the number of elements in the array: 5

Enter 5 integer value(s):
Element [0]: 12
Element [1]: 45
Element [2]: 3
Element [3]: 78
Element [4]: 21

===================================
           RESULTS SUMMARY
===================================
Array Entered      : [12, 45, 3, 78, 21]
Maximum Value       : 78
Index of Maximum    : 3
===================================
```

### 2. Pair Sum
```bash
javac PairSum.java
java PairSum
```
**Sample interaction (pair found):**
```
Enter the number of elements in the array: 5

Enter 5 integer value(s):
Element [0]: 2
Element [1]: 7
Element [2]: 11
Element [3]: 15
Element [4]: 4

Enter the Target Sum: 9

===================================
           RESULTS SUMMARY
===================================
Target Sum          : 9
Pair Found          : Yes
Indices             : [0, 1]
Values              : 2 and 7
Equation            : 2 + 7 = 9
===================================
```

**Sample interaction (no pair found):**
```
Enter the number of elements in the array: 3

Enter 3 integer value(s):
Element [0]: 1
Element [1]: 2
Element [2]: 3

Enter the Target Sum: 100

===================================
           RESULTS SUMMARY
===================================
Target Sum          : 100
Pair Found          : No
No pair of numbers in the array sums to 100.
===================================
```

## Algorithm Notes

### Find Maximum (Linear Search)
- Traverses the array once, keeping track of the largest value seen so
  far and its index.
- **Time Complexity:** O(n), where n is the number of elements.

### Pair Sum (Brute Force / Nested Loop)
- Uses two nested loops to check every possible pair of elements
  `(i, j)` where `j > i`, comparing `numbers[i] + numbers[j]` against
  the target sum.
- Stops at the first matching pair found (assumes a unique pair is
  being searched for).
- **Time Complexity:** O(n²), where n is the number of elements, since
  every pair combination is potentially checked.

## Project Structure
```
Lab2/
│
├── FindMax.java
├── PairSum.java
└── README.md
```
