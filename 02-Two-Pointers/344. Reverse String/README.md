# 344. Reverse String

| Property | Value |
| :--- | :--- |
| **Difficulty** | Easy |
| **Category** | Two Pointers / String |
| **LeetCode** | [344. Reverse String](https://leetcode.com/problems/reverse-string/) |
| **Solution** | [344. Reverse String.java](./344.%20Reverse%20String.java) |

---

## Problem Statement

Write a function that reverses a string. The input string is given as an array of characters `s`.

You must do this by modifying the input array **in-place** with **`O(1)`** extra memory.

---

## Examples & Test Cases

### Example 1
```text
Input: s = ["h","e","l","l","o"]
Output: ["o","l","l","e","h"]
```

### Example 2
```text
Input: s = ["H","a","n","n","a","h"]
Output: ["h","a","n","n","a","H"]
```

### Additional Edge-Case Test Cases
| Input (`s`) | Expected Output | Notes |
| :--- | :--- | :--- |
| `["a"]` | `["a"]` | Single character (loop does not execute) |
| `["a","b"]` | `["b","a"]` | Even length minimum |
| `["a","b","a"]` | `["a","b","a"]` | Palindrome string |

---

## Constraints

- `1 <= s.length <= 10⁵`
- `s[i]` is a printable ASCII character.

---

## Approach & Intuition

**Technique:** Two Pointers (Opposite Ends)

Place one pointer at the start of the array (`start = 0`) and one at the end (`end = s.length - 1`). Swap the two characters and move both pointers inward until they meet or cross (`start >= end`).

When the array has odd length, the middle character stays in place untouched (`start == end` stops the loop).

### Algorithm
1. Initialize `start = 0`, `end = s.length - 1`.
2. While `start < end`:
   - Swap `s[start]` and `s[end]` using a temporary `char temp`.
   - Increment `start` and decrement `end`.

### Dry Run (`s = ['h', 'e', 'l', 'l', 'o']`)
| Step | `start` | `end` | Swap | Array After |
| :--- | :--- | :--- | :--- | :--- |
| 1 | `0` | `4` | `'h' ↔ 'o'` | `['o', 'e', 'l', 'l', 'h']` |
| 2 | `1` | `3` | `'e' ↔ 'l'` | `['o', 'l', 'l', 'e', 'h']` |
| End | `2` | `2` | — | `start < end` is false → done |

---

## Complexity Analysis

| Metric | Complexity | Explanation |
| :--- | :--- | :--- |
| **Time** | $O(n)$ | Performs exactly $\lfloor n / 2 \rfloor$ swaps. |
| **Space** | $O(1)$ | Modifies `s` in-place using only `start`, `end`, and `temp`. |
