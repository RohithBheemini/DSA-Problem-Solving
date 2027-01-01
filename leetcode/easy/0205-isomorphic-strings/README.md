# Isomorphic Strings

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two strings `s` and `t`, *determine if they are isomorphic*.

Two strings `s` and `t` are isomorphic if the characters in `s` can be replaced to get `t`.

All occurrences of a character must be replaced with another character while preserving the order of characters. No two characters may map to the same character, but a character may map to itself.

 

Original
Java
 **Example 1:** 

 **Input:** s = "egg", t = "add"

 **Output:** true

 **Explanation:** 

The strings `s` and `t` can be made identical by:

- Mapping `'e'` to `'a'`.
- Mapping `'g'` to `'d'`.

 **Example 2:** 

 **Input:** s = "f11", t = "b23"

 **Output:** false

 **Explanation:** 

The strings `s` and `t` can not be made identical as `'1'` needs to be mapped to both `'2'` and `'3'`.

 **Example 3:** 

 **Input:** s = "paper", t = "title"

 **Output:** true

 

 **Constraints:** 

- `1 <= s.length <= 5 * 104`
- `t.length == s.length`
- `s` and `t` consist of any valid ascii character.

## Solution

**Language:** Java  
**Runtime:** 13 ms (beats 49.09%)  
**Memory:** 44.9 MB (beats 5.43%)  
**Submitted:** 2027-01-01T16:30:24.850Z  

```java
class Solution {
    public boolean isIsomorphic(String s, String t) {
        if(s.length()!=t.length()) return false;
        HashMap<Character,Character> mpp=new HashMap<>();
        HashMap<Character,Character> mpp2=new HashMap<>();
        for(int i=0;i<s.length();i++){
            if(mpp.containsKey(s.charAt(i))){
                if(mpp.get(s.charAt(i)).equals(t.charAt(i))){
                    continue;
                }
                else{
                    return false;
                }
            }
            else{
                mpp.put(s.charAt(i),t.charAt(i));
            }
            if(mpp2.containsKey(t.charAt(i))){
                if(mpp2.get(t.charAt(i)).equals(s.charAt(i))){
                    continue;
                }
                else{
                    return false;
                }
            }
            else{
                mpp2.put(t.charAt(i),s.charAt(i));
            }
        }
        return true;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/isomorphic-strings/)