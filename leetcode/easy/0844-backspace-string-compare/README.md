# Backspace String Compare

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two strings `s` and `t`, return `true` *if they are equal when both are typed into empty text editors*. `'#'` means a backspace character.

Note that after backspacing an empty text, the text will continue empty.

 

Original
Java
 **Example 1:** 

```
Input: s = "ab#c", t = "ad#c"
Output: true
Explanation: Both s and t become "ac".

```

 **Example 2:** 

```
Input: s = "ab##", t = "c#d#"
Output: true
Explanation: Both s and t become "".

```

 **Example 3:** 

```
Input: s = "a#c", t = "b"
Output: false
Explanation: s becomes "c" while t becomes "b".

```

 

 **Constraints:** 

- `1 <= s.length, t.length <= 200`
- `s` and `t` only contain lowercase letters and `'#'` characters.

 

 **Follow up:** Can you solve it in `O(n)` time and `O(1)` space?

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 91.96%)  
**Memory:** 42.3 MB (beats 83.84%)  
**Submitted:** 2026-12-18T02:29:24.286Z  

```java
class Solution {
    public boolean backspaceCompare(String s, String t) {
        StringBuilder a = new StringBuilder();
        StringBuilder b = new StringBuilder();

        for (char ch : s.toCharArray()) {
            if (ch == '#') {
                if (a.length() > 0)
                    a.deleteCharAt(a.length() - 1);
            }
            else
                a.append(ch);
        }

        for (char ch : t.toCharArray()) {
            if (ch == '#') {
                if (b.length() > 0)
                    b.deleteCharAt(b.length() - 1);
            }
            else
                b.append(ch);
        }

        return a.toString().equals(b.toString());
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/backspace-string-compare/)