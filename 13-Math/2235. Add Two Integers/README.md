# 2235. Add Two Integers

| Property | Value |
| :--- | :--- |
| **Difficulty** | Easy |
| **Category** | Math |
| **LeetCode** | [2235. Add Two Integers](https://leetcode.com/problems/add-two-integers/) |
| **Solution** | [2235. Add Two Integers.java](./2235.%20Add%20Two%20Integers.java) |

---

## Problem Statement

Given two integers `num1` and `num2`, return *the **sum** of the two integers*.

---

## Examples & Test Cases

### Example 1
```text
Input: num1 = 12, num2 = 5
Output: 17
Explanation: num1 is 12, num2 is 5, and their sum is 12 + 5 = 17, so 17 is returned.
```

### Example 2
```text
Input: num1 = -10, num2 = 4
Output: -6
Explanation: num1 + num2 = -6, so -6 is returned.
```

### Additional Edge-Case Test Cases
| Input (`num1`, `num2`) | Expected Output | Notes |
| :--- | :--- | :--- |
| `0`, `0` | `0` | Both inputs zero |
| `-100`, `-100` | `-200` | Lower constraint boundary |
| `100`, `100` | `200` | Upper constraint boundary |

---

## Constraints

- `-100 <= num1, num2 <= 100`

---

## Approach & Intuition

**Technique:** Direct Arithmetic

Return the sum of `num1` and `num2` directly using the `+` operator. Given the small constraints (`[-100, 100]`), the sum always lies in `[-200, 200]`, so integer overflow cannot occur.

### Algorithm
1. Return `num1 + num2`.

---

## Complexity Analysis

| Metric | Complexity | Explanation |
| :--- | :--- | :--- |
| **Time** | $O(1)$ | Single constant-time integer addition. |
| **Space** | $O(1)$ | No extra memory allocated. |
