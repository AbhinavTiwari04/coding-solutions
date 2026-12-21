# Wiggle Sort II

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer array `nums`, reorder it such that `nums[0] < nums[1] > nums[2] < nums[3]...`.

You may assume the input array always has a valid answer.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,5,1,1,6,4]
Output: [1,6,1,5,1,4]
Explanation: [1,4,1,5,1,6] is also accepted.

```

 **Example 2:** 

```
Input: nums = [1,3,2,2,3,1]
Output: [2,3,1,3,1,2]

```

 

 **Constraints:** 

- `1 <= nums.length <= 5 * 104`
- `0 <= nums[i] <= 5000`
- It is guaranteed that there will be an answer for the given input `nums`.

 

 **Follow Up:** Can you do it in `O(n)` time and/or **in-place** with `O(1)` extra space?

## Solution

**Language:** Java  
**Runtime:** 10 ms (beats 23.56%)  
**Memory:** 48.6 MB (beats 14.91%)  
**Submitted:** 2026-12-21T10:44:36.035Z  

```java
class Solution {
    public void wiggleSort(int[] nums) {
     Arrays.sort(nums);   
     int b[]=nums.clone();
     int j=0;
     for(int i=0;i<nums.length;i+=2,j++){
        nums[i]=b[j];
     }
     for(int i=1;i<nums.length-1 && j<b.length;i+=2,j++){
        nums[i]=b[j];
     }
     for(int i=0;i<nums.length-1;i++)
        if(nums[i]==nums[i+1])
            specialCase(nums,i);
    }
    public void specialCase(int nums[],int end){
        Stack<Integer>st=new Stack<>();
        for(int i=0;i<=end;i++){
            st.push(nums[i]);
        }
        int si=end+1;
        for(int i=0;si<nums.length;i++,si++)
            nums[i]=nums[si];
        for(int e=nums.length-1;!st.isEmpty();e--)
            nums[e]=st.pop();
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/wiggle-sort-ii/)