# 2413. Smallest Even Multiple

| Property | Value |
| :--- | :--- |
| **Difficulty** | Easy |
| **Category** | Math / Number Theory |
| **LeetCode** | [2413. Smallest Even Multiple](https://leetcode.com/problems/smallest-even-multiple/) |
| **Solution** | [2413. Smallest Even Multiple.java](./2413.%20Smallest%20Even%20Multiple.java) |

---

## Problem Statement

Given a **positive** integer `n`, return *the smallest positive integer that is a multiple of **both** `2` and `n`*.

---

## Examples & Test Cases

### Example 1
```text
Input: n = 5
Output: 10
Explanation: The smallest multiple of both 5 and 2 is 10.
```

### Example 2
```text
Input: n = 6
Output: 6
Explanation: The smallest multiple of both 6 and 2 is 6. Note that a number is a multiple of itself.
```

### Additional Edge-Case Test Cases
| Input (`n`) | Expected Output | Notes |
| :--- | :--- | :--- |
| `1` | `2` | Smallest positive odd integer |
| `2` | `2` | Smallest positive even integer |
| `149` | `298` | Large odd constraint value |
| `150` | `150` | Upper constraint boundary (even) |

---

## Constraints

- `1 <= n <= 150`

---

## Approach & Intuition

**Technique:** Parity Formula (Branchless LCM)

The problem asks for $\text{lcm}(n, 2)$:
- If `n` is **even** (`n % 2 == 0`), `n` is already divisible by `2`, so the answer is `n`.
- If `n` is **odd** (`n % 2 == 1`), `n` and `2` are coprime, so the smallest common multiple is `2 * n`.

Both cases combine into a single branchless expression:
```java
return n * (n % 2 + 1);
```
- Even `n`: `n * (0 + 1) = n`
- Odd `n`: `n * (1 + 1) = 2n`

### Dry Run
- `n = 5` → `5 * (5 % 2 + 1) = 5 * (1 + 1) = 10`
- `n = 6` → `6 * (6 % 2 + 1) = 6 * (0 + 1) = 6`

---

## Complexity Analysis

| Metric | Complexity | Explanation |
| :--- | :--- | :--- |
| **Time** | $O(1)$ | Fixed number of constant-time arithmetic operations. |
| **Space** | $O(1)$ | No extra space used. |

---

## Alternative Note

- Using bit manipulation: `return n << (n & 1);` achieves the same branchless result (shifts left by 1 bit to multiply by 2 when odd, leaves unchanged when even).
