# 7. Reverse Integer

| Property | Value |
| :--- | :--- |
| **Difficulty** | Medium |
| **Category** | Math |
| **LeetCode** | [7. Reverse Integer](https://leetcode.com/problems/reverse-integer/) |
| **Solution** | [7. Reverse Integer.java](./7.%20Reverse%20Integer.java) |

---

## Problem Statement

Given a signed 32-bit integer `x`, return `x` *with its digits reversed*. If reversing `x` causes the value to go outside the signed 32-bit integer range `[-2³¹, 2³¹ - 1]`, then return `0`.

**Assume the environment does not allow you to store 64-bit integers (signed or unsigned).**

---

## Examples & Test Cases

### Example 1
```text
Input: x = 123
Output: 321
```

### Example 2
```text
Input: x = -123
Output: -321
```

### Example 3
```text
Input: x = 120
Output: 21
```

### Additional Edge-Case Test Cases
| Input (`x`) | Expected Output | Notes |
| :--- | :--- | :--- |
| `0` | `0` | Zero input |
| `1534236469` | `0` | Reversed value (`9646324351`) overflows 32-bit `int` |
| `-2147483648` | `0` | `Integer.MIN_VALUE` reversed overflows |
| `-120` | `-21` | Negative number with trailing zero |

---

## Constraints

- `-2³¹ <= x <= 2³¹ - 1` (`-2147483648` to `2147483647`)

---

## Approach & Intuition

**Technique:** Arithmetic Digit Reversal

Java's modulo operator preserves the sign of the dividend (e.g., `-123 % 10 == -3` and `-123 / 10 == -12`), so the exact same loop handles both positive and negative numbers seamlessly:
- Pop the last digit: `revDigit = x % 10`.
- Push it onto the reversed result: `revNum = revNum * 10 + revDigit`.
- Truncate `x`: `x /= 10`.

In the current implementation, `revNum` is stored in a `long` so that after reversing all digits, we can check whether `revNum` lies within `[-2147483648, 2147483647]` before casting back to `int`, returning `0` if it overflows.

### Algorithm
1. Initialize `long revNum = 0`.
2. While `x != 0`:
   - `revDigit = x % 10`
   - `revNum = revNum * 10 + revDigit`
   - `x /= 10`
3. If `revNum >= Integer.MIN_VALUE && revNum <= Integer.MAX_VALUE`, return `(int) revNum`.
4. Otherwise return `0`.

### Dry Run (`x = -123`)
| Iteration | `x` | `revDigit` | `revNum` |
| :--- | :--- | :--- | :--- |
| 1 | `-123` | `-3` | `-3` |
| 2 | `-12` | `-2` | `-32` |
| 3 | `-1` | `-1` | `-321` |
| End | `0` | — | `-321` (in 32-bit range → returns `-321`) |

---

## Complexity Analysis

| Metric | Complexity | Explanation |
| :--- | :--- | :--- |
| **Time** | $O(\log_{10} |x|)$ | One iteration per digit (at most 10 iterations for a 32-bit signed integer). |
| **Space** | $O(1)$ | Uses only scalar variables. |

---

## Important Note (Strict 32-Bit Environment Constraint)

The problem statement asks to avoid 64-bit types (`long`). In interviews, use a **pre-multiplication overflow check** with a 32-bit `int rev`:
```java
if (rev > Integer.MAX_VALUE / 10 || (rev == Integer.MAX_VALUE / 10 && digit > 7)) return 0;
if (rev < Integer.MIN_VALUE / 10 || (rev == Integer.MIN_VALUE / 10 && digit < -8)) return 0;
rev = rev * 10 + digit;
```
(Since `Integer.MAX_VALUE = 2147483647` ends in `7` and `Integer.MIN_VALUE = -2147483648` ends in `-8`.)
