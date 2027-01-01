# Valid Anagram

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two strings `s` and `t`, return `true` if `t` is an anagram of `s`, and `false` otherwise.

 

Original
Java
 **Example 1:** 

 **Input:** s = "anagram", t = "nagaram"

 **Output:** true

 **Example 2:** 

 **Input:** s = "rat", t = "car"

 **Output:** false

 

 **Constraints:** 

- `1 <= s.length, t.length <= 5 * 104`
- `s` and `t` consist of lowercase English letters.

 

 **Follow up:** What if the inputs contain Unicode characters? How would you adapt your solution to such a case?

## Solution

**Language:** Java  
**Runtime:** 34 ms (beats 5.17%)  
**Memory:** 45 MB (beats 50.21%)  
**Submitted:** 2027-01-01T17:15:27.582Z  

```java
class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()) return false;
        HashMap<Character,Integer> mpp=new HashMap<>();
        for(int i=0;i<s.length();i++){
            if(mpp.containsKey(s.charAt(i))){
                mpp.put(s.charAt(i),mpp.get(s.charAt(i))+1);
            }
            else{
                mpp.put(s.charAt(i),1);
            }
            if(mpp.containsKey(t.charAt(i))){
                mpp.put(t.charAt(i),mpp.get(t.charAt(i))-1);
            }
            else{
                mpp.put(t.charAt(i),-1);
            }
        }
        for(char ch:mpp.keySet()){
            if(mpp.get(ch)!=0) return false;
        }
        return true;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/valid-anagram/)