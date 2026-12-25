# 1952. Three Divisors

| Property | Value |
| :--- | :--- |
| **Difficulty** | Easy |
| **Category** | Math |
| **LeetCode** | [1952. Three Divisors](https://leetcode.com/problems/three-divisors/) |
| **Solution** | [1952. Three Divisors.java](./1952.%20Three%20Divisors.java) |

---

## Problem Statement

Given an integer `n`, return `true` *if `n` has **exactly three positive divisors***. Otherwise, return `false`.

An integer `m` is a **divisor** of `n` if there exists an integer `k` such that `n = k * m`.

---

## Examples & Test Cases

### Example 1
```text
Input: n = 2
Output: false
Explanation: 2 has only two divisors: 1 and 2.
```

### Example 2
```text
Input: n = 4
Output: true
Explanation: 4 has three divisors: 1, 2, and 4.
```

### Additional Edge-Case Test Cases
| Input (`n`) | Expected Output | Notes |
| :--- | :--- | :--- |
| `1` | `false` | Only 1 divisor (`1`) |
| `9` | `true` | `3²` → divisors are `1, 3, 9` |
| `16` | `false` | `4²` (composite base) → 5 divisors (`1, 2, 4, 8, 16`) |
| `25` | `true` | `5²` → divisors are `1, 5, 25` |

---

## Constraints

- `1 <= n <= 10⁴`

---

## Approach & Intuition

**Implemented Technique:** Direct Divisor Counting

A straightforward way to check whether `n` has exactly three positive divisors is to test every integer `i` from `1` to `n`:
- Increment `count` whenever `n % i == 0`.
- After the loop finishes, return `true` if `count == 3`, otherwise `false`.

### Algorithm
1. Initialize `count = 0`.
2. For `i = 1` to `n`:
   - If `n % i == 0`, increment `count`.
3. Return `count == 3`.

### Dry Run (`n = 4`)
- `i = 1`: `4 % 1 == 0` → `count = 1`
- `i = 2`: `4 % 2 == 0` → `count = 2`
- `i = 3`: `4 % 3 != 0` → `count = 2`
- `i = 4`: `4 % 4 == 0` → `count = 3`
- Returns `true`.

---

## Complexity Analysis

| Metric | Complexity | Explanation |
| :--- | :--- | :--- |
| **Time** | $O(n)$ | Iterates through all integers from `1` to `n`. |
| **Space** | $O(1)$ | Uses only two integer variables (`count`, `i`). |

---

## Optimal Alternative (Math Insight)

A positive integer `n` has **exactly 3 positive divisors if and only if $n = p^2$ for some prime number $p$** (its divisors are `1`, `p`, and `p²`).
- Compute `int root = (int) Math.sqrt(n)`.
- Verify `root * root == n` and `root` is prime (checked in $O(\sqrt{\text{root}}) = O(n^{1/4})$ time).
- This improves runtime from $O(n)$ to **$O(n^{1/4})$** (or **$O(\sqrt{n})$** using a simple divisor-pair loop).
