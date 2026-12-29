# Check Good Integer

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given a positive integer `n`.

Let `digitSum` be the sum of the digits of `n`, and let `squareSum` be the sum of the squares of the digits of `n`.

An integer is called **good** if `squareSum - digitSum >= 50`.

Return `true` if `n` is good. Otherwise, return `false`.

 

Original
Java
 **Example 1:** 

 **Input:** n = 1000

 **Output:** false

 **Explanation:** 

- The digits of 1000 are 1, 0, 0, and 0.
- The `digitSum` is `1 + 0 + 0 + 0 = 1`.
- The `squareSum` is `12 + 02 + 02 + 02 = 1`.
- The `squareSum - digitSum` is `1 - 1 = 0`. As 0 is not greater than or equal to 50, the output is `false`.

 **Example 2:** 

 **Input:** n = 19

 **Output:** true

 **Explanation:** 

- The digits of 19 are 1 and 9.
- The `digitSum` is `1 + 9 = 10`.
- The `squareSum` is `12 + 92 = 1 + 81 = 82`.
- The `squareSum - digitSum` is `82 - 10 = 72`. As 72 is greater than or equal to 50, the output is `true`.

 

 **Constraints:** 

- `1 <= n <= 109`

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 100.00%)  
**Memory:** 42.3 MB (beats 11.31%)  
**Submitted:** 2026-12-29T17:40:29.301Z  

```java
class Solution {
    public boolean checkGoodInteger(int n) {
        int net=0;
        while(n>0){
            int t=n%10;
            n/=10;
            net+=t*t-t;
        }
        return net>=50?true:false;        
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/check-good-integer/)