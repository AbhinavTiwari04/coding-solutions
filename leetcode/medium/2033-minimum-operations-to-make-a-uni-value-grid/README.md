# Minimum Operations to Make a Uni-Value Grid

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given a 2D integer `grid` of size `m x n` and an integer `x`.

In one operation, you can **add** `x` to or **subtract** `x` from any element in the `grid`.

A **uni-value grid** is a grid where all the elements of it are equal.

Return the **minimum** number of operations to make the grid **uni-value**. If it is not possible, return -1.

 

Original
Java
 **Example 1:** 

```
Input: grid = [[2,4],[6,8]], x = 2
Output: 4
Explanation: We can make every element equal to 4 by doing the following: 
- Add x to 2 once.
- Subtract x from 6 once.
- Subtract x from 8 twice.
A total of 4 operations were used.

```

 **Example 2:** 

```
Input: grid = [[1,5],[2,3]], x = 1
Output: 5
Explanation: We can make every element equal to 3.

```

 **Example 3:** 

```
Input: grid = [[1,2],[3,4]], x = 2
Output: -1
Explanation: It is impossible to make every element equal.

```

 

 **Constraints:** 

- `m == grid.length`
- `n == grid[i].length`
- `1 <= m, n <= 105`
- `1 <= m * n <= 105`
- `1 <= x, grid[i][j] <= 104`

## Solution

**Language:** Java  
**Runtime:** 1 ms  
**Memory:** 42 MB  
**Submitted:** 2026-12-29T12:41:08.273Z  

```java
class Solution {
    public int minOperations(int[][] grid, int x) {
       //median approach
       int ans=0;
       List<Integer>l=new ArrayList<>();
       for(int a[]:grid){
        for(int p:a){
            l.add(p);
        }
       }
       Collections.sort(l);
       int len=l.size();
    //    System.out.println(len+" l1");
       int m= l.get(len/2-1);
      for(Integer k:l){
        if(k==m)continue;
        double p=0;
        if(k<m)
        p=(m-k)/x;
        else
        p=(k-m)/x;
        if(p<=0)return -1;
        ans+=p;
        String t=p+"";
        int id=t.indexOf(".");
        id+=1;
        System.out.print(m+" ");
        for(;id<t.length();id++){
            if(t.charAt(id)!='0')return -1;
        }
      }
      
        return ans;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/minimum-operations-to-make-a-uni-value-grid/)