# Maximum Gap

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer array `nums`, return *the maximum difference between two successive elements in its sorted form*. If the array contains less than two elements, return `0`.

You must write an algorithm that runs in linear time and uses linear extra space.

 

Original
Java
 **Example 1:** 

```
Input: nums = [3,6,9,1]
Output: 3
Explanation: The sorted form of the array is [1,3,6,9], either (3,6) or (6,9) has the maximum difference 3.

```

 **Example 2:** 

```
Input: nums = [10]
Output: 0
Explanation: The array contains less than 2 elements, therefore return 0.

```

 

 **Constraints:** 

- `1 <= nums.length <= 105`
- `0 <= nums[i] <= 109`

## Solution

**Language:** Java  
**Runtime:** 46 ms (beats 39.17%)  
**Memory:** 90.6 MB (beats 24.37%)  
**Submitted:** 2026-12-25T05:04:13.685Z  

```java
class Solution {
    public int maximumGap(int[] nums) {
       int len=nums.length;
       Arrays.sort(nums);
       if(len==2)return nums[1]-nums[0];
       int gap=0;
       for(int i=1;i<len;i++)
        gap=Math.max(gap, nums[i]-nums[i-1]);
       if(len>2)
        gap=Math.max(gap,nums[1]-nums[0]);    
       return gap;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/maximum-gap/)