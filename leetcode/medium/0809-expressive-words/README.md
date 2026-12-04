# Expressive Words

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Sometimes people repeat letters to represent extra feeling. For example:

- "hello" -> "heeellooo"
- "hi" -> "hiiii"

In these strings like `"heeellooo"`, we have groups of adjacent letters that are all the same: `"h"`, `"eee"`, `"ll"`, `"ooo"`.

You are given a string `s` and an array of query strings `words`. A query word is  **stretchy**  if it can be made to be equal to `s` by any number of applications of the following extension operation: choose a group consisting of characters `c`, and add some number of characters `c` to the group so that the size of the group is  **three or more**.

- For example, starting with "hello", we could do an extension on the group "o" to get "hellooo", but we cannot get "helloo" since the group "oo" has a size less than three. Also, we could do another extension like "ll" -> "lllll" to get "helllllooo". If s = "helllllooo", then the query word "hello" would be stretchy because of these two extension operations: query = "hello" -> "hellooo" -> "helllllooo" = s.

Return  *the number of query strings that are  **stretchy***.

 

Original
Java
 **Example 1:** 

```
Input: s = "heeellooo", words = ["hello", "hi", "helo"]
Output: 1
Explanation: 
We can extend "e" and "o" in the word "hello" to get "heeellooo".
We can't extend "helo" to get "heeellooo" because the group "ll" is not size 3 or more.

```

 **Example 2:** 

```
Input: s = "zzzzzyyyyy", words = ["zzyy","zy","zyy"]
Output: 3

```

 

 **Constraints:** 

- 1 <= s.length, words.length <= 100
- 1 <= words[i].length <= 100
- s and words[i] consist of lowercase letters.

## Solution

**Language:** Java  
**Runtime:** 22 ms (beats 6.48%)  
**Memory:** 49.3 MB (beats 5.12%)  
**Submitted:** 2026-12-04T13:30:14.274Z  

```java
class Solution {
    public int expressiveWords(String ref, String[] words) {
        int c=0;
        for(String a:words){
            if(expresso(a,ref)){
                System.out.println(a);
                c++;
            }
        }
        return c;
    }
    public boolean expresso(String a, String ref){
        // if(ref.length()<a.length())return false;

        int l=0,r=0;
        while(l<a.length()){
            //workstation string
            int t=1;
            char x=a.charAt(l);
            while(l<a.length()-1 && a.charAt(l)==a.charAt(l+1)){
                l++;
                t++;
            }
            
            // master string
            int t2=0;
            while(r<ref.length()){
                if(ref.charAt(r)!=x)break;
                t2++;
                r++;
            }
            r--;
            if(t2==2 && t!=t2){
            System.out.println("here up "+t+" t "+t2+" "+x);
            return false;
            }
            if(t>t2){
            System.out.println("here at,"+t+" t "+t2+" "+a);
            return false;
            }
              l++;r++;  
        }
        if(r<ref.length())return false;
        return true;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/expressive-words/)