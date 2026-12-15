
# BYT Task 11 – Refactoring Report

Student: Mykytchenko Oleksandr  
Student ID: s34043

## Description

The goal of task was to improve the existing code by removing code smells without changing how the program works.

## Refactoring

| Exercise | Code Smell | Refactoring Technique |
|---|---|---|
| ex1 – Matcher | Long Method | Extract Method – divided the logic into smaller methods. |
| ex2 – Configuration | Duplicated Code | Extract Method – created reusable methods. |
| ex3 – Expression | Switch Statement | Replace Conditional with Polymorphism – used an Operation interface. |
| ex4 – Person | Duplicated Code | Extract Class – created PersonFormatter. |
| ex5 – CsvWriter | Long Method | Extract Method – simplified CSV formatting. |
| ex6 – TicTacToe | Duplicated Conditions | Replaced repeated checks with winning combinations. |

## Testing

The original tests were kept unchanged. All 16 test methods passed in the local compatibility test run.

## Conclusion

The code is now easier to read, understand and maintain. The original functionality was preserved.
