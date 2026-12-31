# Majority Element

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array `nums` of size `n`, return *the majority element*.

The majority element is the element that appears more than `⌊n / 2⌋` times. You may assume that the majority element always exists in the array.

 

Original
Java
 **Example 1:** 

```
Input: nums = [3,2,3]
Output: 3

```

 **Example 2:** 

```
Input: nums = [2,2,1,1,1,2,2]
Output: 2

```

 

 **Constraints:** 

- `n == nums.length`
- `1 <= n <= 5 * 104`
- `-109 <= nums[i] <= 109`
- The input is generated such that a majority element will exist in the array.

 

 **Follow-up:** Could you solve the problem in linear time and in `O(1)` space?

## Solution

**Language:** Java  
**Runtime:** 20 ms (beats 13.96%)  
**Memory:** 55.7 MB (beats 74.09%)  
**Submitted:** 2026-12-31T18:10:48.019Z  

```java
class Solution {
    public int majorityElement(int[] nums) {
        int cnt=0;
        if(nums.length==0) return -1;
        if(nums.length==1) return nums[0];
        HashMap<Integer,Integer> mpp=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(mpp.containsKey(nums[i])){
                int k=mpp.get(nums[i]);
                mpp.put(nums[i],k+1);
                if(k+1>nums.length/2) return nums[i];
            }
            else{
                mpp.put(nums[i],1);
            }
        }
        return -1;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/majority-element/)