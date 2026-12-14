# Set Mismatch

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You have a set of integers `s`, which originally contains all the numbers from `1` to `n`. Unfortunately, due to some error, one of the numbers in `s` got duplicated to another number in the set, which results in  **repetition of one**  number and  **loss of another**  number.

You are given an integer array `nums` representing the data status of this set after the error.

Find the number that occurs twice and the number that is missing and return  *them in the form of an array*.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,2,2,4]
Output: [2,3]

```

 **Example 2:** 

```
Input: nums = [1,1]
Output: [1,2]

```

 

 **Constraints:** 

- 2 <= nums.length <= 104
- 1 <= nums[i] <= 104

## Solution

**Language:** Java  
**Runtime:** 14 ms (beats 36.93%)  
**Memory:** 46.6 MB (beats 94.35%)  
**Submitted:** 2026-12-14T12:31:29.089Z  

```java
class Solution {
    public int[] findErrorNums(int[] nums) {
        HashSet<Integer>hs=new HashSet<>();
        int mis=0,val=0;
        for(int n:nums)
            if(hs.contains(n)){
                mis=n;
            }else
                hs.add(n);
        for(int i=1;i<=nums.length;i++)
            if(!hs.contains(i)){
                val=i;
                break;
            }
        return new int[]{mis,val};
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/set-mismatch/)