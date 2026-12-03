# Sort Vowels in a String

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a  **0-indexed**  string `s`,  **permute**  `s` to get a new string `t` such that:

- All consonants remain in their original places. More formally, if there is an index i with 0 <= i < s.length such that s[i] is a consonant, then t[i] = s[i].
- The vowels must be sorted in the nondecreasing order of their ASCII values. More formally, for pairs of indices i, j with 0 <= i < j < s.length such that s[i] and s[j] are vowels, then t[i] must not have a higher ASCII value than t[j].

Return  *the resulting string*.

The vowels are `'a'`, `'e'`, `'i'`, `'o'`, and `'u'`, and they can appear in lowercase or uppercase. Consonants comprise all letters that are not vowels.

 

Original
Java
 **Example 1:** 

```
Input: s = "lEetcOde"
Output: "lEOtcede"
Explanation: 'E', 'O', and 'e' are the vowels in s; 'l', 't', 'c', and 'd' are all consonants. The vowels are sorted according to their ASCII values, and the consonants remain in the same places.

```

 **Example 2:** 

```
Input: s = "lYmpH"
Output: "lYmpH"
Explanation: There are no vowels in s (all characters in s are consonants), so we return "lYmpH".

```

 

 **Constraints:** 

- 1 <= s.length <= 105
- s consists only of letters of the English alphabet in uppercase and lowercase.

## Solution

**Language:** Java  
**Runtime:** 82 ms (beats 11.13%)  
**Memory:** 47.2 MB (beats 53.38%)  
**Submitted:** 2026-12-03T12:02:23.341Z  

```java
class Solution {
    public String sortVowels(String s) {
        PriorityQueue<Character> pq=new PriorityQueue<>();
        char a[]=s.toCharArray();
        for(char x:a){
            if(x=='a' || x=='e' ||x=='i' ||x=='o' ||x=='u' ||x=='A' ||x=='E' ||x=='I' ||x=='O' ||x=='U')
                pq.offer(x);
        }
        for(int i=0;i<a.length;i++){
            char x=a[i];
            if(x=='a' || x=='e' ||x=='i' ||x=='o' ||x=='u' ||x=='A' ||x=='E' ||x=='I' ||x=='O' ||x=='U')
            a[i]=pq.poll();
        }
        return new String(a);
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/sort-vowels-in-a-string/)