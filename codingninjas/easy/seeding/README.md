# Seeding

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

# Seeding
Easy
0/40
Average time to solve is 10m
Contributed by
Prakhar
128 upvotes
## Problem statement
Send feedback

Sam is planting trees on the upper half region (separated by the left diagonal) of the square shared field.

For every value of ‘N’, print the field if the trees are represented by ‘*’.

 **Example:** ```
Input: ‘N’ = 3

Output: 
 ** *
 ** 
*

```
Detailed explanation (Input/output format, Notes, Images)
 **Constraints :** ```
1 <= T <= 10
1 <= N <= 25
Time Limit: 1 sec

```
 **Sample Input 1:** ```
3

``` **Sample Output 1:** ```
 ** *
 ** 
*

``` **Sample Input 2 :** ```
1

``` **Sample Output 2 :** ```
*

``` **Sample Input 3 :** ```
4

``` **Sample Output 3 :** ```
 ** ** 
 ** *
 ** 
*

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-28T09:49:57.976Z  

```java
public class Solution {
    public static void seeding(int n) {
        for (int i=1; i<=n; i++) {
            for (int j=0; j<n-i+1; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
```

---

[View on Coding Ninjas](https://www.naukri.com/code360/problems/seeding_6581892?leftPanelTabValue=SUBMISSION)