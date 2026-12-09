# Search Insert Position

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a sorted array of distinct integers and a target value, return the index if the target is found. If not, return the index where it would be if it were inserted in order.

You must write an algorithm with `O(log n)` runtime complexity.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,3,5,6], target = 5
Output: 2

```

 **Example 2:** 

```
Input: nums = [1,3,5,6], target = 2
Output: 1

```

 **Example 3:** 

```
Input: nums = [1,3,5,6], target = 7
Output: 4

```

 

 **Constraints:** 

- 1 <= nums.length <= 104
- -104 <= nums[i] <= 104
- nums contains distinct values sorted in ascending order.
- -104 <= target <= 104

## Solution

**Language:** Java  
**Runtime:** 0 ms  
**Memory:** 42 MB  
**Submitted:** 2026-12-09T16:48:16.136Z  

```java
class Solution {
    public int searchInsert(int[] nums, int target) {
        if(nums.length==0) return -1;
        int low =0;
        int high=nums.length-1;
        while(low<high){
            int mid = low+(high-low)/2;
            
            if(mid==target){
                return mid;
            }
            if(mid>target){
                high=mid-1;
            }
            if(mid<target){
                low=mid+1;
            }
        }
        return low+1;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/search-insert-position/)