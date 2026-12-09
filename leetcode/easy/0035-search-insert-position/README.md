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
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 44 MB (beats 90.75%)  
**Submitted:** 2026-12-09T17:09:09.262Z  

```java
class Solution {
    public int searchInsert(int[] nums, int target) {
        if(nums.length==0) return -1;
        if(nums.length==1){
            if(nums[0]==target){return 0;}
            else if(nums[0]>target){return 0;}
            else{return 1;}
        }
        int low =0;
        int high=nums.length-1;
        int mid = low+(high-low)/2;
        while(low<=high){
            mid = low+(high-low)/2;
            
            if(nums[mid]==target){
                return mid;
            }
            if(nums[mid]>target){
                high=mid-1;
            }
            if(nums[mid]<target){
                low=mid+1;
            }
        }
        if(target>nums[nums.length-1]) return nums.length;
        if(target<nums[0]) return 0;
        if(nums[mid]<target) return mid+1;
        return mid;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/search-insert-position/)