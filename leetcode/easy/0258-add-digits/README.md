# Add Digits

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer `num`, repeatedly add all its digits until the result has only one digit, and return it.

 

Original
Java
 **Example 1:** 

```
Input: num = 38
Output: 2
Explanation: The process is
38 --> 3 + 8 --> 11
11 --> 1 + 1 --> 2 
Since 2 has only one digit, return it.

```

 **Example 2:** 

```
Input: num = 0
Output: 0

```

 

 **Constraints:** 

- `0 <= num <= 231 - 1`

 

 **Follow up:** Could you do it without any loop/recursion in `O(1)` runtime?

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 63.83%)  
**Memory:** 42.3 MB (beats 12.97%)  
**Submitted:** 2026-12-22T18:17:45.839Z  

```java
class Solution {
    public int addDigits(int num) {
        while(num>9){
            int temp=num;
            int sum=0;
            while(temp>0){
                sum+=temp%10;
                temp/=10;
            }
            num=sum;
        }
        return num;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/add-digits/)