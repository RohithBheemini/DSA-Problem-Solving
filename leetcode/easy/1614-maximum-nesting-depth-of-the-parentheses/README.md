# Maximum Nesting Depth of the Parentheses

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a  **valid parentheses string**  `s`, return the  **nesting depth**  of `s`. The nesting depth is the  **maximum**  number of nested parentheses.

 

Original
Java
 **Example 1:** 

 **Input:**  s = "(1+(2*3)+((8)/4))+1"

 **Output:**  3

 **Explanation:** 

Digit 8 is inside of 3 nested parentheses in the string.

 **Example 2:** 

 **Input:**  s = "(1)+((2))+(((3)))"

 **Output:**  3

 **Explanation:** 

Digit 3 is inside of 3 nested parentheses in the string.

 **Example 3:** 

 **Input:**  s = "()(())((()()))"

 **Output:**  3

 

 **Constraints:** 

- 1 <= s.length <= 100
- s consists of digits 0-9 and characters '+', '-', '*', '/', '(', and ')'.
- It is guaranteed that parentheses expression s is a VPS.

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 59.52%)  
**Memory:** 42 MB (beats 90.26%)  
**Submitted:** 2026-12-13T13:28:58.575Z  

```java
class Solution {
    public int maxDepth(String s) {
        int cnt=0;
        int dep=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='('){
                dep++;
            }
            if(s.charAt(i)==')'){
                if(dep>=cnt) cnt=dep;
                dep--;
            }
        }
        return cnt;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/maximum-nesting-depth-of-the-parentheses/)