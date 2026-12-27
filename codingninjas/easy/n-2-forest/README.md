# N/2

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

# N/2-Forest
Easy
0/40
Average time to solve is 5m
Contributed by
Prakhar
133 upvotes
## Problem statement
Send feedback

Sam is making a forest visualizer. An N-dimensional forest is represented by the pattern of size NxN filled with ‘*’.

An N/2-dimensional forest is represented by the lower triangle of the pattern filled with ‘*’.

For every value of ‘N’, help sam to print the corresponding N/2-dimensional forest.

 **Example:** ```
Input: ‘N’ = 3

Output: 
* 
 ** 
 ** *

```
Detailed explanation (Input/output format, Notes, Images)
 **Constraints :** ```
1 <= N <= 25
Time Limit: 1 sec

```
 **Sample Input 1:** ```
3

``` **Sample Output 1:** ```
* 
 ** 
 ** *

``` **Explanation Of Sample Input 1 :** ```
For N = 3, fill all the rows and columns in the lower triangle of 3x3 matrix with ‘*’.

``` **Sample Input 2 :** ```
1

``` **Sample Output 2 :** ```
* 

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-27T13:27:45.251Z  

```java
public class Solution {
    public static void nForest(int n) {
        for (int i=0; i<n; i++) {
            for (int j=0; j<=i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
```

---

[View on Coding Ninjas](https://www.naukri.com/code360/problems/n-2-forest_6570178?leftPanelTabValue=SUBMISSION)