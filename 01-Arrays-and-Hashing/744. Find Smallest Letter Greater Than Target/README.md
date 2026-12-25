# 744. Find Smallest Letter Greater Than Target

| Property | Value |
| :--- | :--- |
| **Difficulty** | Easy |
| **Category** | Arrays and Hashing / Binary Search |
| **LeetCode** | [744. Find Smallest Letter Greater Than Target](https://leetcode.com/problems/find-smallest-letter-greater-than-target/) |
| **Solution** | [744. Find Smallest Letter Greater Than Target.java](./744.%20Find%20Smallest%20Letter%20Greater%20Than%20Target.java) |

---

## Problem Statement

You are given an array of characters `letters` that is sorted in **non-decreasing order**, and a character `target`. There are **at least two different** characters in `letters`.

Return *the smallest character in `letters` that is lexicographically greater than `target`*. If such a character does not exist, return the first character in `letters`.

---

## Examples & Test Cases

### Example 1
```text
Input: letters = ["c","f","j"], target = "a"
Output: "c"
Explanation: The smallest character that is lexicographically greater than 'a' in letters is 'c'.
```

### Example 2
```text
Input: letters = ["c","f","j"], target = "c"
Output: "f"
Explanation: The smallest character that is lexicographically greater than 'c' in letters is 'f'.
```

### Example 3
```text
Input: letters = ["x","x","y","y"], target = "z"
Output: "x"
Explanation: There are no characters in letters that is lexicographically greater than 'z' so we return letters[0].
```

### Additional Edge-Case Test Cases
| Input (`letters`, `target`) | Expected Output | Notes |
| :--- | :--- | :--- |
| `["c","f","j"]`, `"j"` | `"c"` | Target equals last element → wraps around |
| `["c","f","j"]`, `"d"` | `"f"` | Target falls strictly between two elements |
| `["e","e","e","n","n"]`, `"e"` | `"n"` | Duplicates equal to target must be skipped |

---

## Constraints

- `2 <= letters.length <= 10⁴`
- `letters[i]` is a lowercase English letter.
- `letters` is sorted in **non-decreasing** order.
- `letters` contains **at least two different** characters.
- `target` is a lowercase English letter.

---

## Approach & Intuition

**Technique:** Binary Search (Upper Bound with Modulo Wrap-Around)

We want the **first** index where `letters[i] > target` (strictly greater, not equal).
- Compute `middle = start + (end - start) / 2` (overflow-safe).
- If `letters[middle] > target`, `middle` is a valid candidate, so keep searching the left half (`end = middle - 1`) to see if an even smaller valid index exists.
- Otherwise (`letters[middle] <= target`), `middle` is too small (or equal), so discard the left half (`start = middle + 1`).

When the loop ends (`start > end`), `start` points to the smallest character strictly greater than `target`—or equals `letters.length` if no such character exists.
Using **`letters[start % letters.length]`** cleanly wraps `start == letters.length` back to index `0`.

### Algorithm
1. Initialize `start = 0`, `end = letters.length - 1`.
2. While `start <= end`:
   - `int middle = start + (end - start) / 2;`
   - If `letters[middle] > target`, set `end = middle - 1`.
   - Else set `start = middle + 1`.
3. Return `letters[start % letters.length]`.

### Dry Run (`letters = ["c", "f", "j"]`, `target = "c"`)
| Iteration | `start` | `end` | `middle` | `letters[middle]` | Action |
| :--- | :--- | :--- | :--- | :--- | :--- |
| 1 | `0` | `2` | `1` | `'f'` | `'f' > 'c'` → `end = 0` |
| 2 | `0` | `0` | `0` | `'c'` | `'c' <= 'c'` → `start = 1` |
| End | `1` | `0` | — | — | Return `letters[1 % 3]` = `'f'` |

---

## Complexity Analysis

| Metric | Complexity | Explanation |
| :--- | :--- | :--- |
| **Time** | $O(\log n)$ | Standard binary search halves the search range every iteration. |
| **Space** | $O(1)$ | Uses only constant pointer variables (`start`, `end`, `middle`). |
