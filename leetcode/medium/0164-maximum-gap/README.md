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
**Runtime:** 51 ms (beats 10.37%)  
**Memory:** 90.4 MB (beats 43.88%)  
**Submitted:** 2026-12-25T04:56:11.609Z  

```java
class Solution {
    public int maximumGap(int[] nums) {
       if(nums.length==2)return Math.abs(nums[0]-nums[1]);
       Arrays.sort(nums);
       if(nums.length==3){
        return Math.max(nums[1]-nums[0], nums[2]-nums[1]);
       }
       int gap=0;
       for(int i=1;i<nums.length-1;i++){
        int left=Math.abs(nums[i]-nums[i-1]);
        int right=Math.abs(nums[i]-nums[i+1]);
        gap=Math.max(gap, Math.max(left,right));
       } 
       return gap;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/maximum-gap/)