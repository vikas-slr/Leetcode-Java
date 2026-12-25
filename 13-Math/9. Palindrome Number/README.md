# 9. Palindrome Number

| Property | Value |
| :--- | :--- |
| **Difficulty** | Easy |
| **Category** | Math |
| **LeetCode** | [9. Palindrome Number](https://leetcode.com/problems/palindrome-number/) |
| **Solution** | [9. Palindrome Number.java](./9.%20Palindrome%20Number.java) |

---

## Problem Statement

Given an integer `x`, return `true` *if `x` is a **palindrome**, and `false` otherwise*.

---

## Examples & Test Cases

### Example 1
```text
Input: x = 121
Output: true
Explanation: 121 reads as 121 from left to right and from right to left.
```

### Example 2
```text
Input: x = -121
Output: false
Explanation: From left to right, it reads -121. From right to left, it becomes 121-. Therefore it is not a palindrome.
```

### Example 3
```text
Input: x = 10
Output: false
Explanation: Reads 01 from right to left. Therefore it is not a palindrome.
```

### Additional Edge-Case Test Cases
| Input (`x`) | Expected Output | Notes |
| :--- | :--- | :--- |
| `0` | `true` | Single digit zero is a palindrome |
| `7` | `true` | Single-digit positive integer |
| `1221` | `true` | Even number of digits |
| `12345` | `false` | Standard non-palindrome |

---

## Constraints

- `-2³¹ <= x <= 2³¹ - 1`

**Follow-up:** Could you solve it without converting the integer to a string?

---

## Approach & Intuition

**Technique:** Mathematical Reversal (No String Conversion)

First, reject impossible cases immediately:
- Any **negative number** (`x < 0`) is never a palindrome because of the leading `-` sign.
- Any **non-zero number ending in `0`** (`x % 10 == 0 && x != 0`) is never a palindrome because no non-zero integer starts with `0`.

Then reverse a copy (`temp`) of `x` digit by digit into `revNum` and compare `revNum == x`.

### Algorithm
1. If `x < 0 || (x % 10 == 0 && x != 0)`, return `false`.
2. Initialize `revNum = 0`, `temp = x`.
3. While `temp != 0`:
   - `revDigit = temp % 10`
   - `revNum = revNum * 10 + revDigit`
   - `temp /= 10`
4. Return `revNum == x || x == 0`.

### Dry Run (`x = 121`)
| Iteration | `temp` | `revDigit` | `revNum` |
| :--- | :--- | :--- | :--- |
| 1 | `121` | `1` | `1` |
| 2 | `12` | `2` | `12` |
| 3 | `1` | `1` | `121` |
| End | `0` | — | `revNum == 121 == x` → returns `true` |

---

## Complexity Analysis

| Metric | Complexity | Explanation |
| :--- | :--- | :--- |
| **Time** | $O(\log_{10} x)$ | Processes each digit of `x` once. |
| **Space** | $O(1)$ | No string conversion or extra data structures are used. |

---

## Optimization Note (Reverse Half)

Reversing **all** digits in a 32-bit `int` can overflow for large non-palindromes near `Integer.MAX_VALUE`. The classic optimal variant reverses only the **second half** of the number while `x > reversedHalf`:
- If `x` has even length, check `x == reversedHalf`.
- If `x` has odd length, discard the middle digit and check `x == reversedHalf / 10`.
This prevents integer overflow entirely and cuts the number of iterations in half.
