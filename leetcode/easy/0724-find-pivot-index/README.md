# Find Pivot Index

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array of integers `nums`, calculate the  **pivot index**  of this array.

The  **pivot index**  is the index where the sum of all the numbers  **strictly**  to the left of the index is equal to the sum of all the numbers  **strictly**  to the index's right.

If the index is on the left edge of the array, then the left sum is `0` because there are no elements to the left. This also applies to the right edge of the array.

Return  *the  **leftmost pivot index***. If no such index exists, return `-1`.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,7,3,6,5,6]
Output: 3
Explanation:
The pivot index is 3.
Left sum = nums[0] + nums[1] + nums[2] = 1 + 7 + 3 = 11
Right sum = nums[4] + nums[5] = 5 + 6 = 11

```

 **Example 2:** 

```
Input: nums = [1,2,3]
Output: -1
Explanation:
There is no index that satisfies the conditions in the problem statement.
```

 **Example 3:** 

```
Input: nums = [2,1,-1]
Output: 0
Explanation:
The pivot index is 0.
Left sum = 0 (no elements to the left of index 0)
Right sum = nums[1] + nums[2] = 1 + -1 = 0

```

 

 **Constraints:** 

- 1 <= nums.length <= 104
- -1000 <= nums[i] <= 1000

 

 **Note:**  This question is the same as 1991: https://leetcode.com/problems/find-the-middle-index-in-array/

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 100.00%)  
**Memory:** 46.6 MB (beats 89.18%)  
**Submitted:** 2026-12-14T11:31:41.432Z  

```java
class Solution {
    public int pivotIndex(int[] nums) {
        int len=nums.length;
        if(len==1)return 0;
        int l[]=new int[len];
        int r[]=new int[len];
        int i=1,j=len-2;
        l[0]=nums[0];
        r[len-1]=nums[len-1];
        while(i<=len-2 && j>=0){
            l[i]=nums[i]+l[i-1];
            r[j]=nums[j]+r[j+1];
            i++;j--;
        }
        if(len>=2 && r[1]==0)return 0;
        for(i=1;i<len-1;i++){
            if(l[i-1]==r[i+1])return i;
        }
        if(len>=2 && l[len-2]==0)return len-1;
        return -1;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/find-pivot-index/)