# Sqrt(x)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a non-negative integer `x`, return  *the square root of* `x` *rounded down to the nearest integer*. The returned integer should be  **non-negative**  as well.

You  **must not use**  any built-in exponent function or operator.

- For example, do not use pow(x, 0.5) in c++ or x ** 0.5 in python.

 

Original
Java
 **Example 1:** 

```
Input: x = 4
Output: 2
Explanation: The square root of 4 is 2, so we return 2.

```

 **Example 2:** 

```
Input: x = 8
Output: 2
Explanation: The square root of 8 is 2.82842..., and since we round it down to the nearest integer, 2 is returned.

```

 

 **Constraints:** 

- 0 <= x <= 231 - 1

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 95.40%)  
**Memory:** 41.8 MB (beats 89.02%)  
**Submitted:** 2026-12-12T18:18:16.825Z  

```java
class Solution {
    public int mySqrt(int x) {
        int l=0;
        int r=x/2;
        int mid=1;
        if(x==0) return 0;
        if(x==1) return 1;
        while(l<=r){
            mid=l+(r-l)/2;
            if((long)mid*mid==x){
                return mid;
            }
            else if((long)mid*mid>x){
                r=mid-1;
            }
            else{
                l=mid+1;
            }
        }
        return r;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/sqrtx/)