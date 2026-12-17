# Palindrome Linked List

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given the `head` of a singly linked list, return `true` *if it is a **palindrome** or* `false` *otherwise*.

 

 **Example 1:** 

```
Input: head = [1,2,2,1]
Output: true

```

 **Example 2:** 

```
Input: head = [1,2]
Output: false

```

 

 **Constraints:** 

- The number of nodes in the list is in the range `[1, 105]`.
- `0 <= Node.val <= 9`

 

 **Follow up:** Could you do it in `O(n)` time and `O(1)` space?

## Solution

**Language:** Java  
**Runtime:** 8 ms (beats 19.81%)  
**Memory:** 98.9 MB (beats 21.44%)  
**Submitted:** 2026-12-17T13:43:40.073Z  

```java
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public boolean isPalindrome(ListNode head) {
        List<Integer> vals = new ArrayList<>();
        ListNode curr = head;

        while (curr != null) {
            vals.add(curr.val);
            curr = curr.next;
        }

        int left = 0;
        int right = vals.size()-1;

        while (left < right) {
            if (!vals.get(left).equals(vals.get(right)))
                return false;
            left++;
            right--;
        }
        return true;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/palindrome-linked-list/)