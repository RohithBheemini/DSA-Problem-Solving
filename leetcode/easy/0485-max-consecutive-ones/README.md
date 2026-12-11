# Max Consecutive Ones

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a binary array `nums`, return  *the maximum number of consecutive* `1` *'s in the array*.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,1,0,1,1,1]
Output: 3
Explanation: The first two digits or the last three digits are consecutive 1s. The maximum number of consecutive 1s is 3.

```

 **Example 2:** 

```
Input: nums = [1,0,1,1,0,1]
Output: 2

```

 

 **Constraints:** 

- 1 <= nums.length <= 105
- nums[i] is either 0 or 1.

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 99.39%)  
**Memory:** 51.6 MB (beats 93.82%)  
**Submitted:** 2026-12-11T13:35:18.032Z  

```java
class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int cnt=0;
        int mid=0;
        if(nums.length==0) return 0;
        if(nums.length==1){
            if(nums[0]==0) return 0;
            else return 1;
        }
        if(nums.length==2){
            if(nums[0]==0 || nums[1]==0){
                if(nums[0]==0 && nums[1]==0) return 0;
                else return 1;
            }
            else return 2;
        }
        for(int i=0;i<nums.length;i++){
            if(nums[i]==1) mid++;
            else mid=0;
            if(cnt<mid) cnt=mid;
        }
        return cnt;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/max-consecutive-ones/)