# 1281. Subtract the Product and Sum of Digits of an Integer

| Property | Value |
| :--- | :--- |
| **Difficulty** | Easy |
| **Category** | Math |
| **LeetCode** | [1281. Subtract the Product and Sum of Digits of an Integer](https://leetcode.com/problems/subtract-the-product-and-sum-of-digits-of-an-integer/) |
| **Solution** | [1281. Subtract the Product and Sum of Digits of an Integer.java](./1281.%20Subtract%20the%20Product%20and%20Sum%20of%20Digits%20of%20an%20Integer.java) |

---

## Problem Statement

Given an integer number `n`, return the difference between the product of its digits and the sum of its digits.

---

## Examples & Test Cases

### Example 1
```text
Input: n = 234
Output: 15
Explanation:
Product of digits = 2 * 3 * 4 = 24
Sum of digits = 2 + 3 + 4 = 9
Result = 24 - 9 = 15
```

### Example 2
```text
Input: n = 4421
Output: 21
Explanation:
Product of digits = 4 * 4 * 2 * 1 = 32
Sum of digits = 4 + 4 + 2 + 1 = 11
Result = 32 - 11 = 21
```

### Additional Edge-Case Test Cases
| Input (`n`) | Expected Output | Notes |
| :--- | :--- | :--- |
| `1` | `0` | Product `1` − Sum `1` = `0` |
| `10` | `-1` | Product `0` − Sum `1` = `-1` (negative result) |
| `100000` | `-1` | Upper constraint boundary (`0 - 1 = -1`) |

---

## Constraints

- `1 <= n <= 10⁵`

---

## Approach & Intuition

**Technique:** Arithmetic Digit Extraction (Modulo & Division)

Instead of converting `n` to a `String`, extract each digit directly from right to left using integer arithmetic:
- `n % 10` yields the last digit.
- `n / 10` removes the last digit.

Accumulate `sum` (starting at `0`) and `product` (starting at `1`) in a single pass, then return `product - sum`.

### Algorithm
1. Initialize `sum = 0`, `product = 1`.
2. While `n != 0`:
   - `digit = n % 10`
   - `sum += digit`
   - `product *= digit`
   - `n /= 10`
3. Return `product - sum`.

### Dry Run (`n = 234`)
| Iteration | `n` | `digit` | `sum` | `product` |
| :--- | :--- | :--- | :--- | :--- |
| 1 | `234` | `4` | `4` | `4` |
| 2 | `23` | `3` | `7` | `12` |
| 3 | `2` | `2` | `9` | `24` |
| End | `0` | — | `9` | `24` → `24 - 9 = 15` |

---

## Complexity Analysis

| Metric | Complexity | Explanation |
| :--- | :--- | :--- |
| **Time** | $O(\log_{10} n)$ | One iteration per base-10 digit of `n`. |
| **Space** | $O(1)$ | Only constant integer variables are used (no string allocation). |
