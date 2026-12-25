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
**Runtime:** 48 ms (beats 15.79%)  
**Memory:** 90.2 MB (beats 52.21%)  
**Submitted:** 2026-12-25T04:59:23.280Z  

```java
class Solution {
    public int maximumGap(int[] nums) {
       if(nums.length==2)return Math.abs(nums[0]-nums[1]);
       Arrays.sort(nums);
       int gap=0;
       for(int i=1;i<nums.length-1;i++)
        gap=Math.max(gap, Math.max(nums[i]-nums[i-1], nums[i+1]-nums[i]));
       return gap;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/maximum-gap/)