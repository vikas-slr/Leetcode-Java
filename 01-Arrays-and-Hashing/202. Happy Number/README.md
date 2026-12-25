# 202. Happy Number

| Property | Value |
| :--- | :--- |
| **Difficulty** | Easy |
| **Category** | Arrays and Hashing / Math / Cycle Detection |
| **LeetCode** | [202. Happy Number](https://leetcode.com/problems/happy-number/) |
| **Solution** | [202. Happy Number.java](./202.%20Happy%20Number.java) |

---

## Problem Statement

Write an algorithm to determine if a number `n` is a **happy number**.

A **happy number** is a number defined by the following process:
- Starting with any positive integer, replace the number by the sum of the squares of its digits.
- Repeat the process until the number equals `1` (where it will stay), or it loops endlessly in a cycle which does not include `1`.
- Those numbers for which this process **ends in `1`** are happy.

Return `true` if `n` is a happy number, and `false` if not.

---

## Examples & Test Cases

### Example 1
```text
Input: n = 19
Output: true
Explanation:
1² + 9² = 82
8² + 2² = 68
6² + 8² = 100
1² + 0² + 0² = 1
```

### Example 2
```text
Input: n = 2
Output: false
```

### Additional Edge-Case Test Cases
| Input (`n`) | Expected Output | Notes |
| :--- | :--- | :--- |
| `1` | `true` | Immediately satisfies the base condition |
| `4` | `false` | Entry point of the unhappy cycle |
| `7` | `true` | Single-digit happy number (`7 → 49 → 97 → 130 → 10 → 1`) |
| `2147483647` | `false` | Maximum 32-bit signed integer (`2³¹ - 1`) |

---

## Constraints

- `1 <= n <= 2³¹ - 1`

---

## Approach & Intuition

**Technique:** Mathematical Cycle Property (Constant-Space Detection)

When repeatedly replacing a number by the sum of squares of its digits, the sequence either:
1. Reaches **`1`** (a happy number), or
2. Falls into a **unique finite cycle** that contains **`4`**:
   `4 → 16 → 37 → 58 → 89 → 145 → 42 → 20 → 4`

Why is a cycle guaranteed for non-happy numbers? Even the largest 32-bit signed integer (`2,147,483,647`) has 10 digits, so its next value is at most $1^2 + 9 \times 9^2 = 730$. Every number above `243` strictly shrinks in value, so any sequence is bounded inside a small range and must either hit `1` or enter the `4`-cycle.

Instead of storing visited numbers in a `HashSet`, the solution simply loops until `n` becomes `1` or `4`.

### Algorithm
1. Loop while `n != 1 && n != 4`.
2. Compute `squareSum` by extracting each digit with `n % 10`, adding `digit * digit`, and dividing `n` by `10`.
3. Update `n = squareSum`.
4. Return `n == 1`.

### Dry Run (`n = 19`)
| Iteration | `n` (start) | Digit Squares | `squareSum` | Next `n` |
| :--- | :--- | :--- | :--- | :--- |
| 1 | `19` | `9² + 1²` | `82` | `82` |
| 2 | `82` | `2² + 8²` | `68` | `68` |
| 3 | `68` | `8² + 6²` | `100` | `100` |
| 4 | `100` | `0² + 0² + 1²` | `1` | `1` (stop) |

Returns `true`.

---

## Complexity Analysis

| Metric | Complexity | Explanation |
| :--- | :--- | :--- |
| **Time** | $O(\log n)$ | Computing the digit-square sum takes $O(\log_{10} n)$ for the first step. After that, `n` is bounded by a small constant (`≤ 730` for 32-bit ints), so all remaining steps take $O(1)$ time. |
| **Space** | $O(1)$ | Only constant extra variables (`squareSum`, `digit`) are used—no `HashSet` required. |

---

## Alternative Approaches

- **HashSet Cycle Detection:** Store every seen value in a `HashSet<Integer>` and return `false` if a value repeats. Clear and works without memorizing the `4`-cycle property, using $O(\log n)$ extra space.
- **Floyd's Tortoise and Hare:** Advance a `slow` pointer by 1 step and a `fast` pointer by 2 steps until `fast == 1` or `slow == fast`. Achieves $O(1)$ space generically without relying on the hardcoded value `4`.
