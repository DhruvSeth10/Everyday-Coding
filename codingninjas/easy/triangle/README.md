# Triangle

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

# Triangle
Easy
0/40
Average time to solve is 5m
Contributed by
Prakhar
90 upvotes
## Problem statement
Send feedback

Sam is making a Triangular painting for a maths project.

An N-dimensional Triangle is represented by the lower triangle of the pattern filled with integers representing the row number.

For every value of ‘N’, help sam to print the corresponding Triangle.

 **Example:** ```
Input: ‘N’ = 3

Output: 
1
2 2 
3 3 3

```
Detailed explanation (Input/output format, Notes, Images)
 **Constraints :** ```
1 <= N <= 25
Time Limit: 1 sec

```
##### Sample Input 1:
```
3

```
##### Sample Output 1:
```
1 
2 2 
3 3 3

```
##### Sample Input 2 :
```
1

```
##### Sample Output 2 :
```
1

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-27T13:39:22.316Z  

```java
public class Solution {
    public static void nTriangle(int n) {
        for (int i=1; i<=n; i++) {
            for (int j=1; j<=i; j++) {
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }
}
```

---

[View on Coding Ninjas](https://www.naukri.com/code360/problems/triangle_6573690?leftPanelTabValue=SUBMISSION)