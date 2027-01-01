# Taking Input

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You need to perform three separate tasks based on the given input:

- **String Input and Print:** Read a string s (which may contain spaces) and print it as it is.
- **Integer Input and Print:** Read an integer n and print it without any change.
- **Float Input and floor Print:** Read a floating-point number as input, take its floor value, and print as an integer.

 **Examples:** 

```
Input: s = "Hello", n = 20, f = 5.5
Output: 
Hello
20
5
Explanation: 
The string Hello is printed as it is.
The integer 20 is printed without any change.
For floating-point number 5.5, its floor value 5 is printed.
``` ```
Input: s = "GfG", n = 30, f = 8.5
Output: 
GfG
30
8
Explanation: 
The string GfG is printed as it is.
The integer 30 is printed without any change.
For floating-point number 8.5, its floor value 8 is printed.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2027-01-01T15:48:38.292Z  

```java
import java.util.Scanner;

class GFG {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        int n = sc.nextInt();
        float f = sc.nextFloat();

        int ff = (int) Math.floor(f);

        System.out.println(s);
        System.out.println(n);
        System.out.println(ff);

    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/taking-input/1)