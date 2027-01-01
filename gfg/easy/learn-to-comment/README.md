# Learn to Comment

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a program that prints some statements about **GeeksforGeeks**, modify the program to:

- Use a single-line comment to comment out the line that prints Statement 2.
- Use a multi-line comment to comment out the block of code that prints Statement 4.

The program should print only the first and third statements.

 **Note:** Comments are useful in any programming language to describe the purpose of functions or operations. They are ignored by the compiler, so they do not affect the execution of the code.

 **Examples:**  

```
Input: None
Output:
GeeksforGeeks is a computer science portal.
It helps to prepare for technical interviews.
```

## Solution

**Language:** Java  
**Runtime:** 0.03 s  
**Memory:** N/A  
**Submitted:** 2027-01-01T15:40:22.785Z  

```java
class GFG {
    public static void main(String[] args) {

        // Statement 1
        System.out.println("GeeksforGeeks is a computer science portal.");

        // Statement 2
        //System.out.println("GeeksforGeeks provides coding practice problems.");

        // Statement 3
        System.out.println("It helps to prepare for technical interviews.");

        // Statement 4
        //System.out.println(
           // "GeeksforGeeks offers learning resources in various domains.");
        //System.out.println("It helps learners improve their problem-solving skills.");
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/learn-to-comment/1)