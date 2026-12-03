# Sort Characters By Frequency

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string `s`, sort it in  **decreasing order**  based on the  **frequency**  of the characters. The  **frequency**  of a character is the number of times it appears in the string.

Return  *the sorted string*. If there are multiple answers, return  *any of them*.

 

Original
Java
 **Example 1:** 

```
Input: s = "tree"
Output: "eert"
Explanation: 'e' appears twice while 'r' and 't' both appear once.
So 'e' must appear before both 'r' and 't'. Therefore "eetr" is also a valid answer.

```

 **Example 2:** 

```
Input: s = "cccaaa"
Output: "aaaccc"
Explanation: Both 'c' and 'a' appear three times, so both "cccaaa" and "aaaccc" are valid answers.
Note that "cacaca" is incorrect, as the same characters must be together.

```

 **Example 3:** 

```
Input: s = "Aabb"
Output: "bbAa"
Explanation: "bbaA" is also a valid answer, but "Aabb" is incorrect.
Note that 'A' and 'a' are treated as two different characters.

```

 

 **Constraints:** 

- 1 <= s.length <= 5 * 105
- s consists of uppercase and lowercase English letters and digits.

## Solution

**Language:** Java  
**Runtime:** 59 ms (beats 8.67%)  
**Memory:** 47.8 MB (beats 7.18%)  
**Submitted:** 2026-12-03T11:50:09.225Z  

```java
class Solution {
    public String frequencySort(String s) {
        HashMap<Character, Integer>mp=new HashMap<>();
        Character arr[]=new Character[s.length()];
        for(int i=0;i<s.length();i++){
            arr[i]=s.charAt(i);
            mp.put(arr[i], mp.getOrDefault(arr[i],0)+1);
        }
        Arrays.sort(arr, (a,b)->{
            if(!mp.get(a).equals(mp.get(b)))
            return -mp.get(a)+mp.get(b);
            else return b-a;
           });
        StringBuilder sb=new StringBuilder();
        for(Character x: arr){
            sb.append(x);
        }
        return sb.toString();
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/sort-characters-by-frequency/)